package com.example.app.exercises;

/**
 * EXERCISE 1: Encapsulated BankAccount
 *
 * TODO: Implement the BankAccount class below with:
 * 1. A private double field called 'balance'
 * 2. A constructor that takes initialBalance and validates it >= 0
 * 3. deposit(double amount) — must be positive
 * 4. withdraw(double amount) — must be positive and <= balance
 * 5. getBalance() — returns current balance
 * 6. Throw IllegalArgumentException on invalid inputs
 *
 * Run the main method to test your implementation.
 */
public class Exercise1_BankAccount {

    public static void main(String[] args) {
        System.out.println("=== EXERCISE 1: Encapsulated BankAccount ===\n");

        // Uncomment the lines below after implementing the class

        StuBankAccount account = new StuBankAccount(1000.0);
        System.out.println("Balance: " + account.getBalance());  // expected: 1000.0
        
        account.deposit(500);
        System.out.println("After deposit 500: " + account.getBalance());  // expected: 1500.0
        
        account.withdraw(200);
        System.out.println("After withdraw 200: " + account.getBalance()); // expected: 1300.0
        
        // These should throw IllegalArgumentException:
        try { account.deposit(-100); } catch (IllegalArgumentException e) { System.out.println("Caught: " + e.getMessage()); }
        try { account.withdraw(99999); } catch (IllegalArgumentException e) { System.out.println("Caught: " + e.getMessage()); }
        try { new StuBankAccount(-500); } catch (IllegalArgumentException e) { System.out.println("Caught: " + e.getMessage()); }

       // System.out.println("Implement the StuBankAccount class and uncomment the test code!");
    }
}

// YOUR CODE BELOW:
class StuBankAccount {
    private double balance;

    public StuBankAccount(double initialBalance){
        if (initialBalance < 0){
            throw new IllegalArgumentException("Negative initial balance");
        }
        this.balance = initialBalance;
    }

    public void deposit(double amount){
        if (amount <=0){
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        this.balance += amount;
    }

    public void withdraw(double amount){
        if (amount <=0 || amount > this.balance){
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }
        this.balance -= amount;
    }

    public double getBalance(){
        return this.balance;
    }
}