package com.Microservices.ecommerce.inventory_Service.dto;


import lombok.Data;

@Data
public class OrderRequestItemDto {
    private Long productId;
    private Double quantity;
}
