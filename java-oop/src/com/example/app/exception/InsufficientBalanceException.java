package com.example.app.exception;

public class InsufficientBalanceException extends RuntimeException {
    private final double requested;
    private final double available;

    public InsufficientBalanceException(double requested, double available) {
        super("Insufficient balance: requested " + requested + ", available " + available);
        this.requested = requested;
        this.available = available;
    }

    public double getRequested() {
        return requested;
    }

    public double getAvailable() {
        return available;
    }
}
