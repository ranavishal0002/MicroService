package com.Microservices.ecommerce.inventory_Service.dto;


import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDto {

    private List<OrderRequestItemDto> items;
}
