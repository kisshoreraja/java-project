package com.project.bankingsimulator;

import com.project.bankingsimulator.exception.InsufficientFundsException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main class for the ATM Simulator.
 * This class handles all user interaction, menu display, and input/output.
 * It contains the main application loop.
 */
public class Main {

    // These are static because main() is static.
    // In a real (non-console) app, these would be managed differently.
    private static Bank bank = new Bank();
    private static Scanner scanner = new Scanner(System.in);
    private static Account currentAccount = null; // Represents the currently logged-in user

    /**
     * The main entry point for the application.
     */
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println(" Welcome to the Simple Banking Simulator");
        System.out.println("=========================================");

        // Main application loop
        while (true) {
            if (currentAccount == null) {
                showMainMenu();
            } else {
                showUserMenu();
            }
        }
    }

    /**
     * Displays the main menu (for logged-out users).
     */
    private static void showMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Create New Account");
        System.out.println("2. Log In to Existing Account");
        System.out.println("3. Exit");
        System.out.print("Please choose an option: ");

        int choice = readIntInput();

        switch (choice) {
            case 1:
                handleCreateAccount();
                break;
            case 2:
                handleLogin();
                break;
            case 3:
                System.out.println("\nThank you for using the ATM. Goodbye!");
                System.exit(0); // Exits the application
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }

    /**
     * Displays the user menu (for logged-in users).
     */
    private static void showUserMenu() {
        System.out.println("\n--- Welcome, " + currentAccount.getAccountHolderName() + " ---");
        System.out.println("Account Number: " + currentAccount.getAccountNumber());
        System.out.println("---------------------------------");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Log Out");
        System.out.println("5. Exit");
        System.out.print("Please choose an option: ");

        int choice = readIntInput();

        switch (choice) {
            case 1:
                handleCheckBalance();
                break;
            case 2:
                handleDeposit();
                break;
            case 3:
                handleWithdraw();
                break;
            case 4:
                handleLogout();
                break;
            case 5:
                System.out.println("\nThank you for using the ATM. Goodbye!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }

    // --- Menu Action Handlers ---

    /**
     * Handles the logic for creating a new bank account.
     */
    private static void handleCreateAccount() {
        System.out.print("\nEnter your full name: ");
        String name = scanner.nextLine();

        double initialDeposit = readDoubleInput("Enter your initial deposit amount: $");

        // The bank object handles the creation and returns the new account
        Account newAccount = bank.createAccount(name, initialDeposit);
        System.out.println("\nSuccess! Your new account has been created.");
        System.out.println("Your Account Number is: " + newAccount.getAccountNumber());
        System.out.println("Please remember this number to log in.");
    }

    /**
     * Handles the logic for logging in a user.
     */
    private static void handleLogin() {
        System.out.print("\nEnter your account number: ");
        String accNumber = scanner.nextLine();
        
        Account account = bank.getAccount(accNumber);
        
        if (account != null) {
            currentAccount = account;
            System.out.println("Login successful. Welcome, " + currentAccount.getAccountHolderName() + "!");
        } else {
            System.out.println("Login failed. Account not found.");
        }
    }

    /**
     * Handles the logic for checking the account balance.
     */
    private static void handleCheckBalance() {
        System.out.println("\nYour current balance is: " + currentAccount.getBalanceString());
    }

    /**
     * Handles the logic for depositing money.
     */
    private static void handleDeposit() {
        double amount = readDoubleInput("\nEnter deposit amount: $");
        currentAccount.deposit(amount);
        System.out.println("Your new balance is: " + currentAccount.getBalanceString());
    }

    /**
     * Handles the logic for withdrawing money.
     * This demonstrates custom exception handling.
     */
    private static void handleWithdraw() {
        double amount = readDoubleInput("\nEnter withdrawal amount: $");
        try {
            // This method *throws* an exception, so we must catch it.
            currentAccount.withdraw(amount);
            System.out.println("Your new balance is: " + currentAccount.getBalanceString());
        } catch (InsufficientFundsException e) {
            // This is our custom exception!
            System.out.println("\nError: " + e.getMessage());
        }
    }

    /**
     * Handles logging the user out.
     */
    private static void handleLogout() {
        System.out.println("\nYou have been logged out.");
        currentAccount = null; // Set the current user back to null
    }

    // --- Input Utility Methods ---

    /**
     * A helper method to read a double from the user.
     * It includes error handling for invalid input.
     * @param prompt The message to show the user.
     * @return A valid double.
     */
    private static double readDoubleInput(String prompt) {
        double amount = 0;
        while (true) {
            try {
                System.out.print(prompt);
                amount = scanner.nextDouble();
                if (amount < 0) {
                    System.out.println("Amount cannot be negative. Please try again.");
                } else {
                    break; // Valid input
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
            } finally {
                scanner.nextLine(); // Always consume the newline character
            }
        }
        return amount;
    }

    /**
     * A helper method to read an integer from the user.
     * It includes error handling for invalid input.
     * @return A valid integer.
     */
    private static int readIntInput() {
        int choice = 0;
        while (true) {
            try {
                choice = scanner.nextInt();
                break; // Valid input
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
            } finally {
                scanner.nextLine(); // Always consume the newline character
            }
        }
        return choice;
    }
}