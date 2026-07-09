package com.Microservices.ecommerce.Order_Service.repository;

import com.Microservices.ecommerce.Order_Service.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}
