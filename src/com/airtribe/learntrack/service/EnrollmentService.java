package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;

/**
 * Service class containing business logic for Enrollment management.
 */
public class EnrollmentService {
    private EnrollmentRepository enrollmentRepository;
    private StudentService studentService;
    private CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.enrollmentRepository = new EnrollmentRepository();
        this.studentService = studentService;
        this.courseService = courseService;
    }

    /**
     * Enroll a student in a course
     */
    public Enrollment enrollStudent(int studentId, int courseId) 
            throws EntityNotFoundException, InvalidInputException {
        // Verify student exists and is active
        Student student = studentService.getStudentById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException("Cannot enroll an inactive student.");
        }

        // Verify course exists and is active
        Course course = courseService.getCourseById(courseId);
        if (!course.isActive()) {
            throw new InvalidInputException("Cannot enroll in an inactive course.");
        }

        // Check if student is already enrolled in the course
        if (enrollmentRepository.isStudentEnrolledInCourse(studentId, courseId)) {
            throw new InvalidInputException("Student is already enrolled in this course.");
        }

        // Create enrollment
        int enrollmentId = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(enrollmentId, studentId, courseId);
        
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    /**
     * Get all enrollments
     */
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    /**
     * Get enrollments for a specific student
     */
    public List<Enrollment> getEnrollmentsByStudent(int studentId) throws EntityNotFoundException {
        // Verify student exists
        studentService.getStudentById(studentId);
        return enrollmentRepository.findByStudentId(studentId);
    }

    /**
     * Get active enrollments for a specific student
     */
    public List<Enrollment> getActiveEnrollmentsByStudent(int studentId) throws EntityNotFoundException {
        // Verify student exists
        studentService.getStudentById(studentId);
        return enrollmentRepository.findActiveByStudentId(studentId);
    }

    /**
     * Get enrollments for a specific course
     */
    public List<Enrollment> getEnrollmentsByCourse(int courseId) throws EntityNotFoundException {
        // Verify course exists
        courseService.getCourseById(courseId);
        return enrollmentRepository.findByCourseId(courseId);
    }

    /**
     * Get enrollment by ID
     */
    public Enrollment getEnrollmentById(int id) throws EntityNotFoundException {
        Enrollment enrollment = enrollmentRepository.findById(id);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment", id);
        }
        return enrollment;
    }

    /**
     * Update enrollment status
     */
    public Enrollment updateEnrollmentStatus(int enrollmentId, EnrollmentStatus newStatus) 
            throws EntityNotFoundException {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        enrollment.setStatus(newStatus);
        enrollmentRepository.update(enrollment);
        return enrollment;
    }

    /**
     * Mark enrollment as completed
     */
    public void completeEnrollment(int enrollmentId) throws EntityNotFoundException {
        updateEnrollmentStatus(enrollmentId, EnrollmentStatus.COMPLETED);
    }

    /**
     * Cancel an enrollment
     */
    public void cancelEnrollment(int enrollmentId) throws EntityNotFoundException {
        updateEnrollmentStatus(enrollmentId, EnrollmentStatus.CANCELLED);
    }

    /**
     * Delete an enrollment
     */
    public boolean deleteEnrollment(int id) {
        return enrollmentRepository.deleteById(id);
    }

    /**
     * Get total enrollment count
     */
    public int getEnrollmentCount() {
        return enrollmentRepository.count();
    }
}
