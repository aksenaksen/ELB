package com.example.elb.product.infrastructure.persistence.jpa;

import com.example.elb.product.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductJpaRepository extends JpaRepository<Product, Long> {
}