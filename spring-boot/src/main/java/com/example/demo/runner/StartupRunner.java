package com.example.demo.runner;

import com.example.demo.model.Product;
import com.example.demo.service.GreetingService;
import com.example.demo.service.NotificationService;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final ProductService productService;
    private final GreetingService greetingService;
    private final NotificationService notificationService;
    private final String appName;
    private final String appVersion;

    public StartupRunner(
            ProductService productService,
            GreetingService greetingService,
            @Qualifier("email") NotificationService notificationService,
            @Value("${app.name:Spring Demo}") String appName,
            String appVersion) {
        this.productService = productService;
        this.greetingService = greetingService;
        this.notificationService = notificationService;
        this.appName = appName;
        this.appVersion = appVersion;
    }

    @Override
    public void run(String... args) {
        System.out.println();
        System.out.println("================================================");
        System.out.println("  " + appName + " v" + appVersion);
        System.out.println("  Spring Boot is running! All beans are wired.");
        System.out.println("================================================");
        System.out.println();

        System.out.println("--- Dependency Injection Demo ---");
        System.out.println();

        System.out.println("1. GreetingService (uses @Value from application.properties):");
        System.out.println("   " + greetingService.greet("Students"));
        System.out.println();

        System.out.println("2. NotificationService (uses @Qualifier to pick 'email' impl):");
        notificationService.notify("Application started successfully!");
        System.out.println();

        System.out.println("3. ProductService + ProductRepository (constructor injection chain):");
        productService.createProduct(new Product(null, "Laptop", 75000.0));
        productService.createProduct(new Product(null, "Phone", 25000.0));
        productService.createProduct(new Product(null, "Headphones", 3000.0));
        System.out.println("   Added 3 sample products.");
        System.out.println("   All products: " + productService.getAllProducts());
        System.out.println();

        System.out.println("--- Ready! Try these endpoints: ---");
        System.out.println("   GET    http://localhost:8080/api/products");
        System.out.println("   GET    http://localhost:8080/api/products/1");
        System.out.println("   POST   http://localhost:8080/api/products");
        System.out.println("   DELETE http://localhost:8080/api/products/1");
         System.out.println("   PATCH  http://localhost:8080/api/products/1");
        System.out.println("================================================");
        System.out.println();
    }
}
