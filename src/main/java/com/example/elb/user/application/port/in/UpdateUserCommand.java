package com.example.elb.user.application.port.in;

public record UpdateUserCommand(
    String name,
    Integer age,
    Boolean isActive
) {}