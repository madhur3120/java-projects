package com.example.demo.config;

import com.example.demo.model.Product;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public String appVersion() {
        return "1.0.0";
    }

    @Bean(name = "defaultProduct")
    public Product defaultProduct() {
        return new Product(0L, "Sample Product", 0.0);
    }
}
