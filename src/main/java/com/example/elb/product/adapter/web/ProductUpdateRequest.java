package com.example.elb.product.adapter.web;

import com.example.elb.product.application.port.in.UpdateProductCommand;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record ProductUpdateRequest(
        String name,

        String description,

        @Positive(message = "Price must be positive")
        Integer price,

        @PositiveOrZero(message = "Rating must be positive or zero")
        Double rating,

        String category
) {
    public UpdateProductCommand toCommand() {
        return new UpdateProductCommand(name, description, price, rating, category);
    }
}