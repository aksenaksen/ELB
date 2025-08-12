package com.example.elb.product.application.port.in;

public record CreateProductCommand(
    String name,
    String description,
    int price,
    double rating,
    String category
) {}