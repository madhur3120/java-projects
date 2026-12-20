package com.example.app.exercises;

import java.util.*;

/**
 * EXERCISE 5: Mini Order Management System (Capstone)
 *
 * This exercise ties together ALL concepts: OOP, Interfaces, Collections, Exceptions, Packages.
 *
 * TODO:
 * 1. Create an Order class with:
 *    - private fields: orderId (String), customerName (String), amount (double)
 *    - constructor, getters, toString()
 *
 * 2. Create an OrderService interface with:
 *    - void placeOrder(Order order)
 *    - Order getOrderById(String orderId)
 *    - List<Order> getAllOrders()
 *
 * 3. Create OrderServiceImpl implementing OrderService:
 *    - Use a List<Order> for storage
 *    - Use a Map<String, Order> for fast lookups
 *    - Throw a RuntimeException (or custom exception) if order not found
 *
 * 4. In main: register 3 orders, list all, look up by ID, handle missing ID
 */
public class Exercise5_MiniSystem {

    public static void main(String[] args) {
        System.out.println("=== EXERCISE 5: Mini Order Management System ===\n");

        // Uncomment after implementing:
        // StuOrderService service = new StuOrderServiceImpl();
        //
        // service.placeOrder(new StuOrder("ORD-001", "Alice", 1500.0));
        // service.placeOrder(new StuOrder("ORD-002", "Bob", 800.0));
        // service.placeOrder(new StuOrder("ORD-003", "Charlie", 2200.0));
        //
        // System.out.println("All orders:");
        // for (StuOrder order : service.getAllOrders()) {
        //     System.out.println("  " + order);
        // }
        //
        // System.out.println("\nLookup ORD-002: " + service.getOrderById("ORD-002"));
        //
        // try {
        //     service.getOrderById("ORD-999");
        // } catch (RuntimeException e) {
        //     System.out.println("Error: " + e.getMessage());
        // }

        System.out.println("This is the capstone — implement all classes and uncomment!");
    }
}

// YOUR CODE BELOW:
// class StuOrder { ... }
// interface StuOrderService { ... }
// class StuOrderServiceImpl implements StuOrderService { ... }
