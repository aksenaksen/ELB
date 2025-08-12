package com.example.elb.product.application.port.in;

import com.example.elb.product.domain.Product;

public interface UpdateProductUseCase {
    Product updateProduct(Long id, UpdateProductCommand command);
}