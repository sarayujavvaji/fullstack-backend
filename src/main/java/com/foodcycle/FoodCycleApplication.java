package com.foodcycle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.foodcycle")
public class FoodCycleApplication {

    public static void main(String[] args) {
        SpringApplication.run(FoodCycleApplication.class, args);
        System.out.println("========================================");
        System.out.println("🌱 FoodCycle Backend Started Successfully!");
        System.out.println("Server running on: http://localhost:8080");
        System.out.println("API Base URL: http://localhost:8080/api");
        System.out.println("CORS Enabled for: http://localhost:5173");
        System.out.println("========================================");
    }
}
