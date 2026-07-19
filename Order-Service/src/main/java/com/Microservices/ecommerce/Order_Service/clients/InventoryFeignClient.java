package com.Microservices.ecommerce.Order_Service.clients;


import com.Microservices.ecommerce.Order_Service.dto.OrderRequestDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name ="inventory-Service", path = "/api/v1/products")
public interface InventoryFeignClient {

    @PutMapping("/products/reduce-stocks")
    Double reduceStock(@RequestBody OrderRequestDto orderRequestDto);

}
