package com.example.elb.user.application.port.in;

public record CreateUserCommand(
    String name,
    Integer age,
    boolean isActive
) {}