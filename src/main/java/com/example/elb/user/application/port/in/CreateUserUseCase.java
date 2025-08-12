package com.example.elb.user.application.port.in;

import com.example.elb.user.domain.User;

public interface CreateUserUseCase {
    User createUser(CreateUserCommand command);
}