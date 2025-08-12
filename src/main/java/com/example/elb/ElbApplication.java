package com.example.elb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = {
    "com.example.elb.product.infrastructure.persistence",
    "com.example.elb.user.infrastructure.persistence"
})
public class ElbApplication {

    public static void main(String[] args) {
        SpringApplication.run(ElbApplication.class, args);
    }

}
