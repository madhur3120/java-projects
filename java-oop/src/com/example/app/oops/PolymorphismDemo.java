package com.example.app.oops;

import java.util.List;

public class PolymorphismDemo {

    public static void main(String[] args) {
        System.out.println("=== POLYMORPHISM DEMO ===");
        System.out.println("Polymorphism = One interface, many forms\n");

        // --- Runtime Polymorphism (Method Overriding) ---
        System.out.println("--- Runtime Polymorphism (Overriding) ---");
        PaymentMethod card = new CardPayment();
        PaymentMethod upi = new UpiPayment();
        PaymentMethod wallet = new WalletPayment();

        // Same method call, different behavior — decided at RUNTIME
        List<PaymentMethod> methods = List.of(card, upi, wallet);
        for (PaymentMethod pm : methods) {
            pm.pay(500.0);
        }

        // --- Compile-time Polymorphism (Method Overloading) ---
        System.out.println("\n--- Compile-time Polymorphism (Overloading) ---");
        Printer printer = new Printer();
        printer.print("Hello");
        printer.print("Hello", 3);
        printer.print(42);

        // --- Why this matters in backend systems ---
        System.out.println("\n--- Backend scenario: Processing different payment types ---");
        processOrder("ORD-101", new CardPayment(), 1200.0);
        processOrder("ORD-102", new UpiPayment(), 800.0);
        processOrder("ORD-103", new WalletPayment(), 350.0);
    }

    // This method doesn't know or care WHICH payment type — it just works
    static void processOrder(String orderId, PaymentMethod payment, double amount) {
        System.out.println("  Processing " + orderId + ":");
        payment.pay(amount);
    }
}

// --- Interface-based polymorphism (preferred in backend systems) ---
interface PaymentMethod {
    void pay(double amount);
}

class CardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("  Card charged: Rs. " + amount);
    }
}

class UpiPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("  UPI debited: Rs. " + amount);
    }
}

class WalletPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("  Wallet debited: Rs. " + amount);
    }
}

// --- Method overloading example ---
class Printer {
    void print(String msg) {
        System.out.println("  Print string: " + msg);
    }

    void print(String msg, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println("  Print[" + (i + 1) + "]: " + msg);
        }
    }

    void print(int number) {
        System.out.println("  Print number: " + number);
    }
}
