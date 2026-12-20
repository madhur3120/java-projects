package com.example.app.oops;

public class AbstractionDemo {

    public static void main(String[] args) {
        System.out.println("=== ABSTRACTION DEMO ===");
        System.out.println("Abstraction = Hide HOW things work, expose WHAT they do\n");

        // --- Abstract class example ---
        System.out.println("--- Abstract Classes ---");
        NotificationSender emailSender = new EmailSender();
        NotificationSender smsSender = new SmsSender();

        emailSender.send("alice@dev.io", "Your order has shipped!");
        smsSender.send("+91-9876543210", "OTP: 482910");

        // Can't do: new NotificationSender(); // compile error — abstract class

        // --- Interface example ---
        System.out.println("\n--- Interfaces ---");
        Exportable orderReport = new OrderReport("ORD-101", 2500.0);
        Exportable userReport = new UserReport("Alice", "alice@dev.io");

        System.out.println(orderReport.exportToCsv());
        System.out.println(userReport.exportToCsv());
        System.out.println("Order JSON: " + orderReport.exportToJson());

        // --- When to use which? ---
        System.out.println("\n--- Abstract Class vs Interface ---");
        System.out.println("Abstract class: when you have shared state/partial implementation (IS-A)");
        System.out.println("Interface: when you define a capability contract (CAN-DO)");
        System.out.println("A class can implement MULTIPLE interfaces but extend only ONE class");
    }
}

// --- Abstract class: partial implementation + shared state ---
abstract class NotificationSender {
    abstract void send(String recipient, String message);

    void logAttempt(String recipient) {
        System.out.println("  [LOG] Attempting to notify: " + recipient);
    }
}

class EmailSender extends NotificationSender {
    @Override
    void send(String recipient, String message) {
        logAttempt(recipient); // shared behavior from abstract parent
        System.out.println("  Email sent to " + recipient + ": " + message);
    }
}

class SmsSender extends NotificationSender {
    @Override
    void send(String recipient, String message) {
        logAttempt(recipient);
        System.out.println("  SMS sent to " + recipient + ": " + message);
    }
}

// --- Interface: pure behavioral contract ---
interface Exportable {
    String exportToCsv();

    // Default method — added in Java 8, provides optional shared behavior
    default String exportToJson() {
        return "{\"data\": \"" + exportToCsv().replace("\n", " | ") + "\"}";
    }
}

class OrderReport implements Exportable {
    private String orderId;
    private double amount;

    OrderReport(String orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
    }

    @Override
    public String exportToCsv() {
        return "orderId,amount\n" + orderId + "," + amount;
    }
}

class UserReport implements Exportable {
    private String name;
    private String email;

    UserReport(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public String exportToCsv() {
        return "name,email\n" + name + "," + email;
    }
}
