package com.example.elb.product.application.port.in;

import com.example.elb.product.domain.Product;

public interface CreateProductUseCase {
    Product createProduct(CreateProductCommand command);
}