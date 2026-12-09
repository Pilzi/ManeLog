package com.lytanic.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.TimeZone;

@EntityScan(basePackages = {"com.lytanic.database.domain"})
@EnableJpaRepositories(basePackages = {"com.lytanic.database.repository"})
@SpringBootApplication(scanBasePackages={"com.lytanic"})
public class Application {
    static final String STORAGE_TIME_ZONE = "UTC";

    static void main(String[] args) {
        useUtc();
        SpringApplication.run(Application.class, args);
    }

    static void useUtc() {
        TimeZone.setDefault(TimeZone.getTimeZone(STORAGE_TIME_ZONE));
    }
}
