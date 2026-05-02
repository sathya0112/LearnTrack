package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;

import java.util.List;
import java.util.Scanner;

/**
 * Main class - Entry point for the LearnTrack application.
 * Provides a menu-driven console interface for managing students, courses, and enrollments.
 */
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static StudentService studentService = new StudentService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println(AppConstants.WELCOME_MESSAGE);
        System.out.println("=".repeat(60));

        boolean running = true;
        while (running) {
            try {
                displayMainMenu();
                int choice = getIntInput("Enter your choice: ");

                switch (choice) {
                    case MenuOptions.MAIN_MENU_STUDENT_MANAGEMENT:
                        handleStudentManagement();
                        break;
                    case MenuOptions.MAIN_MENU_COURSE_MANAGEMENT:
                        handleCourseManagement();
                        break;
                    case MenuOptions.MAIN_MENU_ENROLLMENT_MANAGEMENT:
                        handleEnrollmentManagement();
                        break;
                    case MenuOptions.MAIN_MENU_EXIT:
                        running = false;
                        System.out.println("\n" + AppConstants.GOODBYE_MESSAGE);
                        break;
                    default:
                        System.out.println("\n" + AppConstants.INVALID_OPTION_MESSAGE);
                }
            } catch (Exception e) {
                System.out.println("\nError: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("MAIN MENU");
        System.out.println("=".repeat(60));
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
        System.out.println("=".repeat(60));
    }

    // ==================== STUDENT MANAGEMENT ====================
    private static void handleStudentManagement() {
        boolean back = false;
        while (!back) {
            try {
                displayStudentMenu();
                int choice = getIntInput("Enter your choice: ");

                switch (choice) {
                    case MenuOptions.STUDENT_ADD:
                        addStudent();
                        break;
                    case MenuOptions.STUDENT_VIEW_ALL:
                        viewAllStudents();
                        break;
                    case MenuOptions.STUDENT_SEARCH_BY_ID:
                        searchStudentById();
                        break;
                    case MenuOptions.STUDENT_DEACTIVATE:
                        deactivateStudent();
                        break;
                    case MenuOptions.STUDENT_BACK:
                        back = true;
                        break;
                    default:
                        System.out.println("\n" + AppConstants.INVALID_OPTION_MESSAGE);
                }
            } catch (Exception e) {
                System.out.println("\nError: " + e.getMessage());
            }
        }
    }

    private static void displayStudentMenu() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("STUDENT MANAGEMENT");
        System.out.println("-".repeat(60));
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Deactivate Student");
        System.out.println("5. Back to Main Menu");
        System.out.println("-".repeat(60));
    }

    private static void addStudent() {
        try {
            System.out.println("\n--- Add New Student ---");
            String firstName = getStringInput("Enter First Name: ");
            String lastName = getStringInput("Enter Last Name: ");
            String email = getStringInput("Enter Email (optional, press Enter to skip): ");
            String batch = getStringInput("Enter Batch: ");

            Student student;
            if (email.trim().isEmpty()) {
                student = studentService.addStudent(firstName, lastName, batch);
            } else {
                student = studentService.addStudent(firstName, lastName, email, batch);
            }

            System.out.println("\n✓ Student added successfully!");
            System.out.println("Student ID: " + student.getId());
            System.out.println("Name: " + student.getDisplayName());
        } catch (InvalidInputException e) {
            System.out.println("\n✗ Failed to add student: " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentService.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println(String.format("%-10s %-20s %-30s %-15s %-10s",
            "ID", "Name", "Email", "Batch", "Status"));
        System.out.println("-".repeat(90));

        for (Student student : students) {
            String status = student.isActive() ? "Active" : "Inactive";
            String email = student.getEmail() != null ? student.getEmail() : "N/A";
            System.out.println(String.format("%-10d %-20s %-30s %-15s %-10s",
                student.getId(),
                student.getDisplayName(),
                email,
                student.getBatch(),
                status));
        }
        System.out.println("\nTotal Students: " + students.size());
    }

    private static void searchStudentById() {
        try {
            int id = getIntInput("\nEnter Student ID: ");
            Student student = studentService.getStudentById(id);

            System.out.println("\n--- Student Details ---");
            System.out.println("ID: " + student.getId());
            System.out.println("Name: " + student.getDisplayName());
            System.out.println("Email: " + (student.getEmail() != null ? student.getEmail() : "N/A"));
            System.out.println("Batch: " + student.getBatch());
            System.out.println("Status: " + (student.isActive() ? "Active" : "Inactive"));
        } catch (EntityNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        try {
            int id = getIntInput("\nEnter Student ID to deactivate: ");
            studentService.deactivateStudent(id);
            System.out.println("\n✓ Student deactivated successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        }
    }

    // ==================== COURSE MANAGEMENT ====================
    private static void handleCourseManagement() {
        boolean back = false;
        while (!back) {
            try {
                displayCourseMenu();
                int choice = getIntInput("Enter your choice: ");

                switch (choice) {
                    case MenuOptions.COURSE_ADD:
                        addCourse();
                        break;
                    case MenuOptions.COURSE_VIEW_ALL:
                        viewAllCourses();
                        break;
                    case MenuOptions.COURSE_TOGGLE_STATUS:
                        toggleCourseStatus();
                        break;
                    case MenuOptions.COURSE_BACK:
                        back = true;
                        break;
                    default:
                        System.out.println("\n" + AppConstants.INVALID_OPTION_MESSAGE);
                }
            } catch (Exception e) {
                System.out.println("\nError: " + e.getMessage());
            }
        }
    }

    private static void displayCourseMenu() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("COURSE MANAGEMENT");
        System.out.println("-".repeat(60));
        System.out.println("1. Add New Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Activate/Deactivate Course");
        System.out.println("4. Back to Main Menu");
        System.out.println("-".repeat(60));
    }

    private static void addCourse() {
        try {
            System.out.println("\n--- Add New Course ---");
            String courseName = getStringInput("Enter Course Name: ");
            String description = getStringInput("Enter Description: ");
            int duration = getIntInput("Enter Duration (in weeks): ");

            Course course = courseService.addCourse(courseName, description, duration);

            System.out.println("\n✓ Course added successfully!");
            System.out.println("Course ID: " + course.getId());
            System.out.println("Course Name: " + course.getCourseName());
        } catch (InvalidInputException e) {
            System.out.println("\n✗ Failed to add course: " + e.getMessage());
        }
    }

    private static void viewAllCourses() {
        System.out.println("\n--- All Courses ---");
        List<Course> courses = courseService.getAllCourses();

        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        System.out.println(String.format("%-10s %-30s %-15s %-10s",
            "ID", "Course Name", "Duration (wks)", "Status"));
        System.out.println("-".repeat(70));

        for (Course course : courses) {
            String status = course.isActive() ? "Active" : "Inactive";
            System.out.println(String.format("%-10d %-30s %-15d %-10s",
                course.getId(),
                course.getCourseName(),
                course.getDurationInWeeks(),
                status));
        }
        System.out.println("\nTotal Courses: " + courses.size());
    }

    private static void toggleCourseStatus() {
        try {
            int id = getIntInput("\nEnter Course ID to toggle status: ");
            courseService.toggleCourseStatus(id);
            Course course = courseService.getCourseById(id);
            System.out.println("\n✓ Course status updated to: " +
                (course.isActive() ? "Active" : "Inactive"));
        } catch (EntityNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        }
    }

    // ==================== ENROLLMENT MANAGEMENT ====================
    private static void handleEnrollmentManagement() {
        boolean back = false;
        while (!back) {
            try {
                displayEnrollmentMenu();
                int choice = getIntInput("Enter your choice: ");

                switch (choice) {
                    case MenuOptions.ENROLLMENT_ENROLL:
                        enrollStudent();
                        break;
                    case MenuOptions.ENROLLMENT_VIEW_BY_STUDENT:
                        viewEnrollmentsByStudent();
                        break;
                    case MenuOptions.ENROLLMENT_UPDATE_STATUS:
                        updateEnrollmentStatus();
                        break;
                    case MenuOptions.ENROLLMENT_VIEW_ALL:
                        viewAllEnrollments();
                        break;
                    case MenuOptions.ENROLLMENT_BACK:
                        back = true;
                        break;
                    default:
                        System.out.println("\n" + AppConstants.INVALID_OPTION_MESSAGE);
                }
            } catch (Exception e) {
                System.out.println("\nError: " + e.getMessage());
            }
        }
    }

    private static void displayEnrollmentMenu() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("ENROLLMENT MANAGEMENT");
        System.out.println("-".repeat(60));
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. View Enrollments by Student");
        System.out.println("3. Update Enrollment Status");
        System.out.println("4. View All Enrollments");
        System.out.println("5. Back to Main Menu");
        System.out.println("-".repeat(60));
    }

    private static void enrollStudent() {
        try {
            System.out.println("\n--- Enroll Student in Course ---");
            int studentId = getIntInput("Enter Student ID: ");
            int courseId = getIntInput("Enter Course ID: ");

            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);

            System.out.println("\n✓ Student enrolled successfully!");
            System.out.println("Enrollment ID: " + enrollment.getId());
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("\n✗ Failed to enroll student: " + e.getMessage());
        }
    }

    private static void viewEnrollmentsByStudent() {
        try {
            int studentId = getIntInput("\nEnter Student ID: ");
            List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);

            if (enrollments.isEmpty()) {
                System.out.println("\nNo enrollments found for this student.");
                return;
            }

            System.out.println("\n--- Enrollments for Student ID: " + studentId + " ---");
            System.out.println(String.format("%-15s %-15s %-20s %-15s",
                "Enrollment ID", "Course ID", "Enrollment Date", "Status"));
            System.out.println("-".repeat(70));

            for (Enrollment enrollment : enrollments) {
                System.out.println(String.format("%-15d %-15d %-20s %-15s",
                    enrollment.getId(),
                    enrollment.getCourseId(),
                    enrollment.getEnrollmentDate(),
                    enrollment.getStatus()));
            }
        } catch (EntityNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        }
    }

    private static void updateEnrollmentStatus() {
        try {
            int enrollmentId = getIntInput("\nEnter Enrollment ID: ");
            System.out.println("\nSelect new status:");
            System.out.println("1. ACTIVE");
            System.out.println("2. COMPLETED");
            System.out.println("3. CANCELLED");
            int statusChoice = getIntInput("Enter choice: ");

            EnrollmentStatus newStatus;
            switch (statusChoice) {
                case 1:
                    newStatus = EnrollmentStatus.ACTIVE;
                    break;
                case 2:
                    newStatus = EnrollmentStatus.COMPLETED;
                    break;
                case 3:
                    newStatus = EnrollmentStatus.CANCELLED;
                    break;
                default:
                    System.out.println("\n✗ Invalid status choice.");
                    return;
            }

            enrollmentService.updateEnrollmentStatus(enrollmentId, newStatus);
            System.out.println("\n✓ Enrollment status updated to: " + newStatus);
        } catch (EntityNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        }
    }

    private static void viewAllEnrollments() {
        System.out.println("\n--- All Enrollments ---");
        List<Enrollment> enrollments = enrollmentService.getAllEnrollments();

        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }

        System.out.println(String.format("%-15s %-15s %-15s %-20s %-15s",
            "Enrollment ID", "Student ID", "Course ID", "Date", "Status"));
        System.out.println("-".repeat(85));

        for (Enrollment enrollment : enrollments) {
            System.out.println(String.format("%-15d %-15d %-15d %-20s %-15s",
                enrollment.getId(),
                enrollment.getStudentId(),
                enrollment.getCourseId(),
                enrollment.getEnrollmentDate(),
                enrollment.getStatus()));
        }
        System.out.println("\nTotal Enrollments: " + enrollments.size());
    }

    // ==================== UTILITY METHODS ====================
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
