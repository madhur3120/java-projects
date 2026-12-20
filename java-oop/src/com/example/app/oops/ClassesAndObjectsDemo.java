package com.example.app.oops;

public class ClassesAndObjectsDemo {

    public static void main(String[] args) {
        System.out.println("=== CLASSES AND OBJECTS DEMO ===\n");

        // --- Class = Blueprint, Object = Instance ---
        System.out.println("--- Creating Objects ---");
        Product laptop = new Product("MacBook Pro", 1_50_000.0);
        Product phone = new Product("iPhone");
        Product defaultProduct = new Product();

        System.out.println(laptop);
        System.out.println(phone);
        System.out.println(defaultProduct);

        // Each object has independent state
        System.out.println("\n--- Independent State ---");
        laptop.applyDiscount(10);
        System.out.println("Laptop after 10% discount: " + laptop);
        System.out.println("Phone unchanged: " + phone);

        // --- Static vs Instance members ---
        System.out.println("\n--- Static vs Instance Members ---");
        System.out.println("Total products created: " + Product.getProductCount());
        System.out.println("Max retries (constant): " + Product.MAX_RETRIES);

        // --- Access modifiers ---
        System.out.println("\n--- Access Modifiers ---");
        System.out.println("public:    accessible everywhere");
        System.out.println("protected: same package + subclasses");
        System.out.println("default:   same package only (no keyword)");
        System.out.println("private:   same class only");
        // laptop.price = 100; // won't compile — price is private
    }
}

class Product {
    static final int MAX_RETRIES = 3; // static constant — shared across all instances
    private static int productCount = 0; // static field — class-level counter

    private String name;    // instance field — each object has its own
    private double price;

    // Constructor overloading — multiple ways to create an object
    public Product() {
        this("Unknown", 0.0);
    }

    public Product(String name) {
        this(name, 0.0); // constructor chaining with this()
    }

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        productCount++; // shared counter increments for every object
    }

    public void applyDiscount(double percent) {
        this.price -= this.price * (percent / 100);
    }

    // Static method — belongs to class, not any object
    public static int getProductCount() {
        // can't access 'this.name' here — no instance context
        return productCount;
    }

    @Override
    public String toString() {
        return "Product{name='" + name + "', price=" + String.format("%.2f", price) + "}";
    }
}
