package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

/**
 * Utility class for validating user inputs.
 */
public class InputValidator {

    // Private constructor to prevent instantiation
    private InputValidator() {
    }

    /**
     * Validate that a string is not null or empty
     */
    public static boolean isValidString(String input) {
        return input != null && !input.trim().isEmpty();
    }

    /**
     * Validate email format (basic validation)
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        // Basic email validation: contains @ and .
        return email.contains("@") && email.contains(".");
    }

    /**
     * Validate that a number is positive
     */
    public static boolean isPositive(int number) {
        return number > 0;
    }

    /**
     * Validate menu option range
     */
    public static void validateMenuOption(int option, int min, int max) throws InvalidInputException {
        if (option < min || option > max) {
            throw new InvalidInputException("Invalid option. Please choose between " + min + " and " + max);
        }
    }

    /**
     * Validate required string field
     */
    public static void validateRequiredField(String field, String fieldName) throws InvalidInputException {
        if (!isValidString(field)) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
    }
}
