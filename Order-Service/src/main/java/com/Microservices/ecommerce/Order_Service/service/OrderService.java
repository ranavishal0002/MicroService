package com.Microservices.ecommerce.Order_Service.service;


import com.Microservices.ecommerce.Order_Service.clients.InventoryFeignClient;
import com.Microservices.ecommerce.Order_Service.dto.OrderRequestDto;
import com.Microservices.ecommerce.Order_Service.entity.OrderEntity;
import com.Microservices.ecommerce.Order_Service.entity.OrderItem;
import com.Microservices.ecommerce.Order_Service.entity.OrderStatus;
import com.Microservices.ecommerce.Order_Service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.query.Order;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ModelMapper modelMapper;
    private final InventoryFeignClient inventoryFeignClient;

//    @Override
    public List<OrderRequestDto> getAllOrders() {
        log.info("Fetching all orders");

        List<OrderEntity> orders = orderRepository.findAll();

        return orders.stream()
                .map(order -> modelMapper.map(order, OrderRequestDto.class))
                .toList();
    }

//    @Override
    public OrderRequestDto getOrderById(Long id) {
        log.info("Fetching order with ID: {}", id);

        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return modelMapper.map(order, OrderRequestDto.class);
    }

    public OrderRequestDto createOrder(OrderRequestDto orderRequestDto) {
        Double totalPrice = inventoryFeignClient.reduceStock(orderRequestDto);
        OrderEntity orders= modelMapper.map(orderRequestDto, OrderEntity.class);

        for(OrderItem orderItem: orders.getItems()){
        orderItem.setOrderEntity(orders);
        }
        orders.getTotalPrice(totalPrice);
        orders.getOrderStatus(OrderStatus.CONFIRMED);

       OrderEntity saveorder =  orderRepository.save(orders);
       return  modelMapper.map(saveorder, OrderRequestDto.class);
    }
}
