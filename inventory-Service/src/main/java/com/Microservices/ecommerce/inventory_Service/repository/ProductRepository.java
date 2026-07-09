package com.Microservices.ecommerce.inventory_Service.repository;

import com.Microservices.ecommerce.inventory_Service.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<ProductEntity,Long> {
}
