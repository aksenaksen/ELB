package com.example.elb.product.adapter.web;

import com.example.elb.product.domain.Product;

public record ProductResponse(
        Long id,
        String name,
        String description,
        int price,
        double rating,
        String category
) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getRating(),
                product.getCategory()
        );
    }
}