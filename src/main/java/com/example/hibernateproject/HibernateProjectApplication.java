package com.example.hibernateproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HibernateProjectApplication {
    public static void main(String[] args) {
        SpringApplication.run(HibernateProjectApplication.class, args);
        System.out.println("Hibernate DAO Project запущен!");
        System.out.println("Available at: http://localhost:8080");
        System.out.println("H2 Console: http://localhost:8080/h2-console");
        System.out.println("Main endpoint: GET /persons/by-city?city=Moscow");
        System.out.println("Test data: 11 users (6 in Moscow)");
    }
}