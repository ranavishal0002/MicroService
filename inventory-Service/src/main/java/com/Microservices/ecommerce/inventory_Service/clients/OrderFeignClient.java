package com.Microservices.ecommerce.inventory_Service.clients;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "Order-Service", path = "api/v1/orders")
public interface OrderFeignClient {

    @GetMapping("/getOrders")
    String helloOrder();
}
