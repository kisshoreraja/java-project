package com.project.bankingsimulator;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Represents the Bank itself.
 * This class acts as a "service" or "manager".
 * It holds all the accounts and manages creating new ones.
 * In a real app, this class would talk to a database.
 */
public class Bank {

    // Using a HashMap to store accounts.
    // The Key is the Account Number (String) for fast lookup.
    // The Value is the Account object itself.
    private Map<String, Account> accounts;
    private Random random;

    public Bank() {
        this.accounts = new HashMap<>();
        this.random = new Random();
    }

    /**
     * Creates a new Account, generates a unique account number,
     * stores it, and returns the new Account object.
     * @param accountHolderName The full name of the account holder.
     * @param initialDeposit The starting deposit.
     * @return The newly created Account.
     */
    public Account createAccount(String accountHolderName, double initialDeposit) {
        // Generate a simple 6-digit account number as a String.
        String accountNumber;
        do {
            accountNumber = String.format("%06d", random.nextInt(1_000_000));
        } while (accounts.containsKey(accountNumber)); // Ensure it's unique

        // Create the new account
        Account newAccount = new Account(accountNumber, accountHolderName, initialDeposit);
        
        // Store it in our "database" (the HashMap)
        accounts.put(accountNumber, newAccount);
        
        return newAccount;
    }

    /**
     * Retrieves an account from the "database" using its account number.
     * @param accountNumber The account number to look up.
     * @return The Account object, or null if not found.
     */
    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
}