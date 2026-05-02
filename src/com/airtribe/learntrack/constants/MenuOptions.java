package com.airtribe.learntrack.constants;

/**
 * Constants for menu options in the application.
 */
public class MenuOptions {
    
    // Main Menu Options
    public static final int MAIN_MENU_STUDENT_MANAGEMENT = 1;
    public static final int MAIN_MENU_COURSE_MANAGEMENT = 2;
    public static final int MAIN_MENU_ENROLLMENT_MANAGEMENT = 3;
    public static final int MAIN_MENU_EXIT = 4;
    
    // Student Management Options
    public static final int STUDENT_ADD = 1;
    public static final int STUDENT_VIEW_ALL = 2;
    public static final int STUDENT_SEARCH_BY_ID = 3;
    public static final int STUDENT_DEACTIVATE = 4;
    public static final int STUDENT_BACK = 5;
    
    // Course Management Options
    public static final int COURSE_ADD = 1;
    public static final int COURSE_VIEW_ALL = 2;
    public static final int COURSE_TOGGLE_STATUS = 3;
    public static final int COURSE_BACK = 4;
    
    // Enrollment Management Options
    public static final int ENROLLMENT_ENROLL = 1;
    public static final int ENROLLMENT_VIEW_BY_STUDENT = 2;
    public static final int ENROLLMENT_UPDATE_STATUS = 3;
    public static final int ENROLLMENT_VIEW_ALL = 4;
    public static final int ENROLLMENT_BACK = 5;
    
    private MenuOptions() {
        // Private constructor to prevent instantiation
    }
}
