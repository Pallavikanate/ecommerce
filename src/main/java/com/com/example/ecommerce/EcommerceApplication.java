package com.example.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EcommerceApplication {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(EcommerceApplication.class);
        app.setWebApplicationType(WebApplicationType.SERVLET); // force web mode
        app.run(args);
    }
}
