package com.example.app.exercises;

import java.util.List;

/**
 * EXERCISE 2: PaymentMethod Polymorphism
 *
 * TODO:
 * 1. Create an interface PaymentMethod with: void pay(double amount)
 * 2. Create CardPayment implementing PaymentMethod — prints "Card: <amount>"
 * 3. Create UpiPayment implementing PaymentMethod — prints "UPI: <amount>"
 * 4. In main: store both in a List<PaymentMethod>, loop and call pay()
 */
public class Exercise2_Polymorphism {

    public static void main(String[] args) {
        System.out.println("=== EXERCISE 2: PaymentMethod Polymorphism ===\n");

        // Uncomment after implementing:
        // List<StuPaymentMethod> methods = List.of(new StuCardPayment(), new StuUpiPayment());
        // for (StuPaymentMethod pm : methods) {
        //     pm.pay(250.0);
        // }

        System.out.println("Implement the interfaces and classes, then uncomment the test code!");
    }
}

// YOUR CODE BELOW:
// interface StuPaymentMethod { ... }
// class StuCardPayment implements StuPaymentMethod { ... }
// class StuUpiPayment implements StuPaymentMethod { ... }
