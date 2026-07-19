package com.Microservices.ecommerce.Order_Service.controller;


import com.Microservices.ecommerce.Order_Service.clients.InventoryFeignClient;
import com.Microservices.ecommerce.Order_Service.dto.OrderRequestDto;
import com.Microservices.ecommerce.Order_Service.dto.OrderRequestItemDto;
import com.Microservices.ecommerce.Order_Service.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/getOrders")
    public String fetchFromInventoryService() {
        return "Hello from Order-Service";
    }

    @PostMapping("/create-order")
    public ResponseEntity<OrderRequestDto> createdOrder(@RequestBody OrderRequestDto orderRequestDto){
       OrderRequestDto orderRequestDto1 = orderService.createOrder(orderRequestDto);
       return ResponseEntity.ok(orderRequestDto1);
    }

    @GetMapping
    public ResponseEntity<List<OrderRequestDto>> getAllOrders() {
        log.info("Fetching all info via controller");
        List<OrderRequestDto> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderRequestDto> getOrderById(@PathVariable Long id) {
        log.info("Fetching order with ID:{} via  controller", id);
        OrderRequestDto order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }
}
