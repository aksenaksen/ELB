package com.example.elb.user.adapter.web;

import com.example.elb.user.application.port.in.UpdateUserCommand;
import jakarta.validation.constraints.Positive;

public record UserUpdateRequest(
        String name,

        @Positive(message = "Age must be positive")
        Integer age,

        Boolean isActive
) {
    public UpdateUserCommand toCommand() {
        return new UpdateUserCommand(name, age, isActive);
    }
}