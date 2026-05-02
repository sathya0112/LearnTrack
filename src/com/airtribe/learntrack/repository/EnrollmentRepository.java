package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository class for managing Enrollment data storage.
 * Uses ArrayList for in-memory storage.
 */
public class EnrollmentRepository {
    // ArrayList to store enrollments (in-memory storage)
    private List<Enrollment> enrollments;

    public EnrollmentRepository() {
        this.enrollments = new ArrayList<>();
    }

    /**
     * Add a new enrollment to the repository
     */
    public void save(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    /**
     * Find an enrollment by ID
     */
    public Enrollment findById(int id) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == id) {
                return enrollment;
            }
        }
        return null;
    }

    /**
     * Get all enrollments
     */
    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments); // Return a copy to prevent external modification
    }

    /**
     * Find enrollments by student ID
     */
    public List<Enrollment> findByStudentId(int studentId) {
        List<Enrollment> studentEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                studentEnrollments.add(enrollment);
            }
        }
        return studentEnrollments;
    }

    /**
     * Find enrollments by course ID
     */
    public List<Enrollment> findByCourseId(int courseId) {
        List<Enrollment> courseEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getCourseId() == courseId) {
                courseEnrollments.add(enrollment);
            }
        }
        return courseEnrollments;
    }

    /**
     * Find active enrollments for a student
     */
    public List<Enrollment> findActiveByStudentId(int studentId) {
        List<Enrollment> activeEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId && 
                enrollment.getStatus() == EnrollmentStatus.ACTIVE) {
                activeEnrollments.add(enrollment);
            }
        }
        return activeEnrollments;
    }

    /**
     * Update an existing enrollment
     */
    public boolean update(Enrollment updatedEnrollment) {
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getId() == updatedEnrollment.getId()) {
                enrollments.set(i, updatedEnrollment);
                return true;
            }
        }
        return false;
    }

    /**
     * Delete an enrollment by ID
     */
    public boolean deleteById(int id) {
        return enrollments.removeIf(enrollment -> enrollment.getId() == id);
    }

    /**
     * Get the total count of enrollments
     */
    public int count() {
        return enrollments.size();
    }

    /**
     * Check if a student is already enrolled in a course
     */
    public boolean isStudentEnrolledInCourse(int studentId, int courseId) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId && 
                enrollment.getCourseId() == courseId &&
                enrollment.getStatus() == EnrollmentStatus.ACTIVE) {
                return true;
            }
        }
        return false;
    }
}
