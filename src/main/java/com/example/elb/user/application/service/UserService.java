package com.example.elb.user.application.service;

import com.example.elb.user.application.port.in.*;
import com.example.elb.user.application.port.out.UserRepositoryPort;
import com.example.elb.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService implements CreateUserUseCase, GetUserUseCase, UpdateUserUseCase, DeleteUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    @Override
    public User createUser(CreateUserCommand command) {
        User user = new User(command.name(), command.age(), command.isActive());
        return userRepositoryPort.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> getUser(Long id) {
        return userRepositoryPort.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<User> getAllUsers(Pageable pageable) {
        return userRepositoryPort.findAll(pageable);
    }

    @Override
    public User updateUser(Long id, UpdateUserCommand command) {
        User existingUser = userRepositoryPort.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        User updatedUser = existingUser.updateProfile(
                command.name(),
                command.age(),
                command.isActive()
        );
        
        return userRepositoryPort.save(updatedUser);
    }

    @Override
    public void deleteUser(Long id) {
        userRepositoryPort.deleteById(id);
    }
}