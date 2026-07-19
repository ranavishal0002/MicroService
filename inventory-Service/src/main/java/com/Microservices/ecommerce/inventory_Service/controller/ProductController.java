package com.Microservices.ecommerce.inventory_Service.controller;


import com.Microservices.ecommerce.inventory_Service.clients.OrderFeignClient;
import com.Microservices.ecommerce.inventory_Service.dto.OrderRequestDto;
import com.Microservices.ecommerce.inventory_Service.dto.ProductDto;
import com.Microservices.ecommerce.inventory_Service.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final ModelMapper modelMapper;
    private final DiscoveryClient discoveryClient;
    private  final RestClient restClient;
    private final OrderFeignClient orderClient;


    @GetMapping("/fetchOrders")
    public String fetchFromOrderService(){

//        ServiceInstance orders = discoveryClient.getInstances("Order-Service").getFirst();
//        return restClient.get()
//                .uri(orders.getUri()+"/api/v1/orders/getOrders")
//                .retrieve().body(String.class);
        return orderClient.helloOrder();
    }

    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllInventory(){
        List<ProductDto> inventories = productService.getAllInventory();
        return ResponseEntity.ok(inventories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id){
        ProductDto inventory = productService.getProductById(id);
        return ResponseEntity.ok(inventory);
    }

    @PutMapping("/reduce-stock")
    public ResponseEntity<Double> reduceStock(@RequestBody OrderRequestDto orderRequestDto){
        Double totalPrice =  productService.reduceStock(orderRequestDto);
        return ResponseEntity.ok(totalPrice);
    }
}
