package com.project.bankingsimulator.exception;

/**
 * This is a custom "checked exception".
 * It is used to signal a specific, preventable error:
 * a user trying to withdraw more money than they have.
 * * By extending Exception, we force the programmer (us, in Main.java)
 * to handle this case using a try-catch block.
 */
public class InsufficientFundsException extends Exception {

    /**
     * Constructor that takes a custom error message.
     * @param message The message to be shown to the user.
     */
    public InsufficientFundsException(String message) {
        // Pass the message up to the parent Exception class
        super(message);
    }
}