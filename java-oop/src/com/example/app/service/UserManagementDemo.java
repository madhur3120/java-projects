package com.example.app.service;

import com.example.app.exception.UserNotFoundException;
import com.example.app.model.User;

public class UserManagementDemo {

    public static void main(String[] args) {
        System.out.println("=== MINI USER MANAGEMENT SYSTEM ===");
        System.out.println("Demonstrates: Packages + Interfaces + Collections + Exceptions\n");

        // Using interface reference — loose coupling
        UserService service = new UserServiceImpl();

        // Register users
        service.register(new User(1L, "Alice", "alice@dev.io"));
        service.register(new User(2L, "Bob", "bob@dev.io"));
        service.register(new User(3L, "Charlie", "charlie@dev.io"));

        // List all users
        System.out.println("--- All registered users ---");
        for (User user : service.getAll()) {
            System.out.println("  " + user);
        }

        // Lookup by ID
        System.out.println("\n--- Lookup by ID ---");
        User found = service.getById(2L);
        System.out.println("Found: " + found);

        // Handle missing user
        System.out.println("\n--- Handling missing user ---");
        try {
            service.getById(99L);
        } catch (UserNotFoundException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
