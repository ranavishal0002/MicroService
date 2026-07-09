package com.Microservices.ecommerce.Order_Service.dto;


import lombok.Data;

@Data
public class OrderRequestItemDto {

    private Long id;
    private Long productId;
    private Integer quantity;
}

