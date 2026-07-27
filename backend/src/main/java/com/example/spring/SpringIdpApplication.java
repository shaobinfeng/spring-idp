package com.example.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.example.spring", "com.idp.demo"})
public class SpringIdpApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringIdpApplication.class, args);
    }
}
