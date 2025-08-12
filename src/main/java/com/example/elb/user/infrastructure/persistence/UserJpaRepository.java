package com.example.elb.user.infrastructure.persistence;

import com.example.elb.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserJpaRepository extends JpaRepository<User, Long> {
}