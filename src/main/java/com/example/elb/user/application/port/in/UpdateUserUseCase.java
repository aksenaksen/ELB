package com.example.elb.user.application.port.in;

import com.example.elb.user.domain.User;

public interface UpdateUserUseCase {
    User updateUser(Long id, UpdateUserCommand command);
}