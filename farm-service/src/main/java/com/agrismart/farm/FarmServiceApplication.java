package com.agrismart.farm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FarmServiceApplication {

    public static void main(String[] args) {

        SpringApplication.run(
            FarmServiceApplication.class,
            args
        );

        System.out.println("======================================");
        System.out.println("🌾 AgriSmart Farm Service Started");
        System.out.println("🚜 Farm Service Port: 8082");
        System.out.println("======================================");
    }
}