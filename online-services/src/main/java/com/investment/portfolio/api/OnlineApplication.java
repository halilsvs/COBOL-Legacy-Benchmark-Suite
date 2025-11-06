package com.investment.portfolio.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Online Services Application
 * Entry point for REST API services
 */
@SpringBootApplication(scanBasePackages = "com.investment.portfolio")
@EntityScan("com.investment.portfolio.entity")
@EnableJpaRepositories("com.investment.portfolio.repository")
public class OnlineApplication {

    public static void main(String[] args) {
        SpringApplication.run(OnlineApplication.class, args);
    }
}
