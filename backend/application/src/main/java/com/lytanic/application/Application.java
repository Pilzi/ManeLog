package com.lytanic.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EntityScan(basePackages = {"com.lytanic.database.domain"})
@EnableJpaRepositories(basePackages = {"com.lytanic.database.repository"})
@SpringBootApplication(scanBasePackages={"com.lytanic"})
public class Application {
    static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
