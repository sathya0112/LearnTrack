package com.airtribe.learntrack.exception;

/**
 * Custom exception thrown when user provides invalid input.
 */
public class InvalidInputException extends Exception {
    
    public InvalidInputException(String message) {
        super(message);
    }
}
