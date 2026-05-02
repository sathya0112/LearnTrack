package com.airtribe.learntrack.constants;

/**
 * Application-wide constants.
 */
public class AppConstants {
    
    // Application Information
    public static final String APP_NAME = "LearnTrack";
    public static final String APP_VERSION = "1.0.0";
    public static final String APP_DESCRIPTION = "Student & Course Management System";
    
    // Display Messages
    public static final String WELCOME_MESSAGE = "Welcome to " + APP_NAME + " - " + APP_DESCRIPTION;
    public static final String GOODBYE_MESSAGE = "Thank you for using " + APP_NAME + ". Goodbye!";
    
    // Error Messages
    public static final String INVALID_OPTION_MESSAGE = "Invalid option selected. Please try again.";
    public static final String INVALID_INPUT_MESSAGE = "Invalid input. Please enter a valid value.";
    
    // Default Values
    public static final int DEFAULT_COURSE_DURATION = 8; // weeks
    
    private AppConstants() {
        // Private constructor to prevent instantiation
    }
}
