package com.example.app.exercises;

import java.util.Map;

/**
 * EXERCISE 4: Custom Exception Handling
 *
 * TODO:
 * 1. Create a custom OrderNotFoundException extending RuntimeException
 *    - Constructor takes orderId (String) and sets message "Order not found: <id>"
 * 2. Write findOrderById(Map<String, String> orders, String orderId)
 *    - Returns the order if found
 *    - Throws OrderNotFoundException if not found
 * 3. In main: call with a valid and invalid ID, catch and log the error
 */
public class Exercise4_CustomException {

    public static void main(String[] args) {
        System.out.println("=== EXERCISE 4: Custom Exception ===\n");

        Map<String, String> orders = Map.of(
            "ORD-101", "MacBook Pro",
            "ORD-102", "iPhone 15"
        );

        // Uncomment after implementing:
        // try {
        //     System.out.println("Found: " + findOrderById(orders, "ORD-101"));
        //     System.out.println("Found: " + findOrderById(orders, "ORD-999"));
        // } catch (StuOrderNotFoundException e) {
        //     System.out.println("Error: " + e.getMessage());
        // }

        System.out.println("Implement the exception class and method, then uncomment!");
    }

    // YOUR CODE BELOW:
    // static String findOrderById(...) { ... }
}

// class StuOrderNotFoundException extends RuntimeException { ... }
