package com.investment.portfolio.batch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Batch Processing Application
 * Entry point for batch jobs
 */
@SpringBootApplication(scanBasePackages = "com.investment.portfolio")
@EntityScan("com.investment.portfolio.entity")
@EnableJpaRepositories("com.investment.portfolio.repository")
public class BatchApplication {

    public static void main(String[] args) {
        SpringApplication.run(BatchApplication.class, args);
    }
}
