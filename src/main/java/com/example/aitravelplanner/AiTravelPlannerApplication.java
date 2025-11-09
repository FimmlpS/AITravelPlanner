package com.example.aitravelplanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
@EnableJpaRepositories(basePackages = "com.example.aitravelplanner.repository")
@ServletComponentScan
public class AiTravelPlannerApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiTravelPlannerApplication.class, args);
    }

}