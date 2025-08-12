package com.example.elb.user.application.port.out;

import com.example.elb.user.domain.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UserRepositoryPort {
    User save(User user);
    Optional<User> findById(Long id);
    Page<User> findAll(Pageable pageable);
    void deleteById(Long id);
}