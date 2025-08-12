package com.example.elb.user.adapter.web;

import com.example.elb.user.application.port.in.CreateUserCommand;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record UserCreateRequest(
        @NotBlank(message = "Name is required")
        String name,

        @NotNull(message = "Age is required")
        @Positive(message = "Age must be positive")
        Integer age,

        @NotNull(message = "Active status is required")
        Boolean isActive
) {
    public CreateUserCommand toCommand() {
        return new CreateUserCommand(name, age, isActive);
    }
}