package com.example.app.oops;

public class EncapsulationDemo {

    public static void main(String[] args) {
        System.out.println("=== ENCAPSULATION DEMO ===");
        System.out.println("Encapsulation = Bundling data + methods, restricting direct access\n");

        // BankAccount account = new BankAccount("Alice", 1000.0);

        BankAccount mayankAccount = new BankAccount("Mayank",1000 );

        // Can't do: account.balance = -500; // compile error — field is private
        System.out.println("Account holder: " + mayankAccount.getOwner());
        System.out.println("Initial balance: " + mayankAccount.getBalance());

        mayankAccount.deposit(500.0);
        System.out.println("After depositing 500: " + mayankAccount.getBalance());

        mayankAccount.withdraw(200.0);
        System.out.println("After withdrawing 200: " + mayankAccount.getBalance());

        // Try invalid operations — the object protects its own state
        System.out.println("\n--- Trying invalid operations ---");
        mayankAccount.deposit(-100); // rejected
        mayankAccount.withdraw(99999); // rejected — insufficient funds
        System.out.println("Balance unchanged: " + mayankAccount.getBalance());
    }
}

class BankAccount {
    // Private fields — only accessible within this class
    private String owner;
    private double balance;

    public BankAccount(String owner, double initialBalance) {
        this.owner = owner;
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.balance = initialBalance;
    }

    // Controlled access via methods — validation ensures invariants
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("  [REJECTED] Deposit amount must be positive, got: " + amount);
            return;
        }
        this.balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > this.balance) {
            System.out.println("  [REJECTED] Invalid withdrawal: " + amount + " (balance: " + balance + ")");
            return;
        }
        this.balance -= amount;
    }

    // Getters — read-only access to private fields
    public double getBalance() {
        return this.balance;
    }

    public String getOwner() {
        return this.owner;
    }
}
