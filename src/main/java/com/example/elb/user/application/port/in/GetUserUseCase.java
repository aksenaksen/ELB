package com.example.elb.user.application.port.in;

import com.example.elb.user.domain.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface GetUserUseCase {
    Optional<User> getUser(Long id);
    Page<User> getAllUsers(Pageable pageable);
}