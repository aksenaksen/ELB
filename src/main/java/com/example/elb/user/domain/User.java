package com.example.elb.user.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Integer age;

    private boolean isActive;

    public User(String name, Integer age, boolean isActive) {
        this.name = name;
        this.age = age;
        this.isActive = isActive;
    }

    public User updateProfile(String name, Integer age, Boolean isActive) {
        if (name != null) this.name = name;
        if (age != null) this.age = age;
        if (isActive != null) this.isActive = isActive;
        return this;
    }
}