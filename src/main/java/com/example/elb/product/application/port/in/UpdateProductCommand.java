package com.example.elb.product.application.port.in;

public record UpdateProductCommand(
    String name,
    String description,
    Integer price,
    Double rating,
    String category
) {}