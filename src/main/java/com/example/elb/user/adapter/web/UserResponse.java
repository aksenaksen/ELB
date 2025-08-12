package com.example.elb.user.adapter.web;

import com.example.elb.user.domain.User;

public record UserResponse(
        Long id,
        String name,
        Integer age,
        boolean isActive
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getAge(),
                user.isActive()
        );
    }
}