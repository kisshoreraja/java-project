package com.project.bankingsimulator;

import com.project.bankingsimulator.exception.InsufficientFundsException;
import java.text.NumberFormat;

/**
 * Represents a single bank account.
 * This class is a "model" or "POJO" (Plain Old Java Object).
 * It demonstrates ENCAPSULATION by keeping its fields private
 * and only allowing modification through methods (deposit, withdraw).
 */
public class Account {

    // --- Fields ---
    private String accountNumber;
    private String accountHolderName;
    
    /**
     * The balance is private. This is the core of encapsulation.
     * No one can just set the balance. They MUST go through
     * the deposit() or withdraw() methods, which contain business logic.
     * * For a real-world app, you would use 'BigDecimal' for financial
     * calculations to avoid floating-point errors. 'double' is fine for this demo.
     */
    private double balance;

    // --- Constructor ---

    public Account(String accountNumber, String accountHolderName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialDeposit;
    }

    // --- Public Methods (The "API" of this class) ---

    /**
     * Adds a positive amount to the balance.
     * @param amount The amount to deposit.
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        this.balance += amount;
        System.out.println("Successfully deposited " + formatCurrency(amount));
    }

    /**
     * Subtracts a positive amount from the balance.
     * @param amount The amount to withdraw.
     * @throws InsufficientFundsException If the amount is greater than the balance.
     */
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        
        // This is the critical business logic.
        if (amount > this.balance) {
            // Throwing our custom exception
            throw new InsufficientFundsException(
                "Insufficient funds. Current balance: " + getBalanceString() +
                ", Requested: " + formatCurrency(amount)
            );
        }
        
        this.balance -= amount;
        System.out.println("Successfully withdrew " + formatCurrency(amount));
    }

    // --- Getters ---
    // Note: There is no setBalance() method. This is intentional!

    /**
     * @return The current balance as a raw double.
     */
    public double getBalance() {
        return this.balance;
    }

    /**
     * @return The current balance as a formatted currency String (e.g., "$1,234.56").
     */
    public String getBalanceString() {
        return formatCurrency(this.balance);
    }
    
    public String getAccountNumber() {
        return this.accountNumber;
    }

    public String getAccountHolderName() {
        return this.accountHolderName;
    }
    
    // --- Private Helper Method ---

    /**
     * Formats a double into a standard currency string.
     * @param amount The amount to format.
     * @return A string like "$100.00".
     */
    private String formatCurrency(double amount) {
        // Use Java's built-in NumberFormat for clean currency formatting.
        return NumberFormat.getCurrencyInstance().format(amount);
    }
}