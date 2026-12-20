package com.example.app.exception;

import java.util.Map;

public class ExceptionDemo {

    public static void main(String[] args) {
        System.out.println("=== EXCEPTION HANDLING DEMO ===\n");

        tryCatchFinallyDemo();
        checkedVsUncheckedDemo();
        customExceptionDemo();
        throwVsThrowsDemo();
    }

    static void tryCatchFinallyDemo() {
        System.out.println("--- try / catch / finally ---");

        // Basic try-catch
        try {
            int result = 10 / 0;
            System.out.println("This line won't execute: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block ALWAYS runs (cleanup, close resources)\n");
        }

        // Parsing with fallback
        String input = "not_a_number";
        int quantity = parseQuantity(input);
        System.out.println("Parsed '" + input + "' -> " + quantity + "\n");
    }

    static int parseQuantity(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException ex) {
            System.out.println("  Invalid number: '" + input + "', defaulting to 0");
            return 0;
        }
    }

    static void checkedVsUncheckedDemo() {
        System.out.println("--- Checked vs Unchecked Exceptions ---");
        System.out.println("Checked (compile-time enforced):");
        System.out.println("  IOException, SQLException — must handle or declare");
        System.out.println("Unchecked (RuntimeException):");
        System.out.println("  NullPointerException, IllegalArgumentException — compiler doesn't force handling");
        System.out.println("  Preferred in backend services for domain errors\n");
    }

    static void customExceptionDemo() {
        System.out.println("--- Custom Domain Exceptions ---");
        Map<Long, String> users = Map.of(1L, "Alice", 2L, "Bob");

        // Successful lookup
        try {
            String user = findUserById(users, 1L);
            System.out.println("Found: " + user);
        } catch (UserNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Failed lookup — triggers custom exception
        try {
            String user = findUserById(users, 99L);
            System.out.println("Found: " + user);
        } catch (UserNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("  (In a REST API, this maps to HTTP 404)\n");
        }
    }

    static String findUserById(Map<Long, String> users, Long id) {
        if (!users.containsKey(id)) {
            throw new UserNotFoundException(id);
        }
        return users.get(id);
    }

    static void throwVsThrowsDemo() {
        System.out.println("--- throw vs throws ---");
        System.out.println("throw:  creates and raises an exception (inside method body)");
        System.out.println("throws: declares what a method MAY throw (in method signature)");

        try {
            validateAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught validation error: " + e.getMessage());
        }
    }

    // 'throws' in signature tells callers this method might throw
    static void validateAge(int age) throws IllegalArgumentException {
        if (age < 0 || age > 150) {
            // 'throw' actually creates and raises the exception
            throw new IllegalArgumentException("Invalid age: " + age);
        }
        System.out.println("Age " + age + " is valid");
    }
}
