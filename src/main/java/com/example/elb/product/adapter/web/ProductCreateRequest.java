package com.example.elb.product.adapter.web;

import com.example.elb.product.application.port.in.CreateProductCommand;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record ProductCreateRequest(
        @NotBlank(message = "Name is required")
        String name,

        String description,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be positive")
        Integer price,

        @NotNull(message = "Rating is required")
        @PositiveOrZero(message = "Rating must be positive or zero")
        Double rating,

        @NotBlank(message = "Category is required")
        String category
) {
    public CreateProductCommand toCommand() {
        return new CreateProductCommand(name, description, price, rating, category);
    }
}