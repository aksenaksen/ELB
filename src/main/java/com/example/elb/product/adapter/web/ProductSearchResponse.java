package com.example.elb.product.adapter.web;

import com.example.elb.product.domain.ProductDocument;

public record ProductSearchResponse(
        String id,
        String name,
        String description,
        int price,
        double rating,
        String category
) {
    public static ProductSearchResponse from(ProductDocument document) {
        return new ProductSearchResponse(
                document.getId(),
                document.getName(),
                document.getDescription(),
                document.getPrice(),
                document.getRating(),
                document.getCategory()
        );
    }
}