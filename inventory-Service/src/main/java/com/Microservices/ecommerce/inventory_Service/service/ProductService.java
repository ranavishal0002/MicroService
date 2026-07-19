package com.Microservices.ecommerce.inventory_Service.service;


import com.Microservices.ecommerce.inventory_Service.dto.OrderRequestDto;
import com.Microservices.ecommerce.inventory_Service.dto.OrderRequestItemDto;
import com.Microservices.ecommerce.inventory_Service.dto.ProductDto;
import com.Microservices.ecommerce.inventory_Service.entity.ProductEntity;
import com.Microservices.ecommerce.inventory_Service.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductService {

    private final  ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public List<ProductDto> getAllInventory(){
        log.info("Fetching all inventory items");
        List<ProductEntity> inventories = productRepository.findAll();
        return inventories.stream()
                .map(productEntity -> modelMapper.map(productEntity, ProductDto.class))
                .toList();
    }

    public ProductDto getProductById(Long id){
        log.info("Fetching Product with ID: {}", id);
        Optional<ProductEntity> inventory = productRepository.findById(id);
        return inventory.map(productEntity -> modelMapper.map(productEntity, ProductDto.class))
                .orElseThrow(()-> new RuntimeException("Inventory not found"));
    }
    @Transactional
    public Double reduceStock(OrderRequestDto orderRequestDto) {
        log.info("Reducing the Stock");
        Double totalPrice =0.0;
        for(OrderRequestItemDto orderRequestItemDto : orderRequestDto.getItems()){
            Long productId = orderRequestItemDto.getProductId();
            Double quantity = orderRequestItemDto.getQuantity();

            ProductEntity product = productRepository.findById(productId).orElseThrow(()-> new RuntimeException("Product not found with ID: "+ productId));

            if(product.getStock()< quantity){
                throw  new RuntimeException("Product can not be fulfilled for given Quantity");
            }
            product.setStock((product.getStock()-quantity));
            productRepository.save(product);
            totalPrice+=quantity*product.getPrice();
        }
        return totalPrice;
    }
}
