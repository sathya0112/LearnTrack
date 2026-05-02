package com.airtribe.learntrack.util;

/**
 * Utility class to generate unique IDs for entities.
 * Demonstrates the use of static fields and methods.
 */
public class IdGenerator {
    // Static fields to maintain ID counters across all instances
    private static int studentIdCounter = 1000;
    private static int courseIdCounter = 2000;
    private static int enrollmentIdCounter = 3000;

    // Private constructor to prevent instantiation
    private IdGenerator() {
    }

    /**
     * Generate next unique Student ID
     */
    public static int getNextStudentId() {
        return ++studentIdCounter;
    }

    /**
     * Generate next unique Course ID
     */
    public static int getNextCourseId() {
        return ++courseIdCounter;
    }

    /**
     * Generate next unique Enrollment ID
     */
    public static int getNextEnrollmentId() {
        return ++enrollmentIdCounter;
    }

    /**
     * Reset all counters (useful for testing)
     */
    public static void resetCounters() {
        studentIdCounter = 1000;
        courseIdCounter = 2000;
        enrollmentIdCounter = 3000;
    }
}
