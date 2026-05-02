package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

/**
 * Service class containing business logic for Course management.
 */
public class CourseService {
    private CourseRepository courseRepository;

    public CourseService() {
        this.courseRepository = new CourseRepository();
    }

    /**
     * Add a new course
     */
    public Course addCourse(String courseName, String description, int durationInWeeks) 
            throws InvalidInputException {
        // Validate inputs
        InputValidator.validateRequiredField(courseName, "Course Name");
        InputValidator.validateRequiredField(description, "Description");
        
        if (!InputValidator.isPositive(durationInWeeks)) {
            throw new InvalidInputException("Duration must be a positive number.");
        }

        // Generate ID and create course
        int courseId = IdGenerator.getNextCourseId();
        Course course = new Course(courseId, courseName, description, durationInWeeks);
        
        courseRepository.save(course);
        return course;
    }

    /**
     * Get all courses
     */
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    /**
     * Get all active courses
     */
    public List<Course> getAllActiveCourses() {
        return courseRepository.findAllActive();
    }

    /**
     * Search for a course by ID
     */
    public Course getCourseById(int id) throws EntityNotFoundException {
        Course course = courseRepository.findById(id);
        if (course == null) {
            throw new EntityNotFoundException("Course", id);
        }
        return course;
    }

    /**
     * Update course information
     */
    public Course updateCourse(int id, String courseName, String description, Integer durationInWeeks) 
            throws EntityNotFoundException, InvalidInputException {
        Course course = getCourseById(id);
        
        // Validate and update inputs
        if (courseName != null && !courseName.trim().isEmpty()) {
            course.setCourseName(courseName);
        }
        if (description != null && !description.trim().isEmpty()) {
            course.setDescription(description);
        }
        if (durationInWeeks != null) {
            if (!InputValidator.isPositive(durationInWeeks)) {
                throw new InvalidInputException("Duration must be a positive number.");
            }
            course.setDurationInWeeks(durationInWeeks);
        }

        courseRepository.update(course);
        return course;
    }

    /**
     * Activate a course
     */
    public void activateCourse(int id) throws EntityNotFoundException {
        Course course = getCourseById(id);
        course.setActive(true);
        courseRepository.update(course);
    }

    /**
     * Deactivate a course
     */
    public void deactivateCourse(int id) throws EntityNotFoundException {
        Course course = getCourseById(id);
        course.setActive(false);
        courseRepository.update(course);
    }

    /**
     * Toggle course active status
     */
    public void toggleCourseStatus(int id) throws EntityNotFoundException {
        Course course = getCourseById(id);
        course.setActive(!course.isActive());
        courseRepository.update(course);
    }

    /**
     * Delete a course permanently
     */
    public boolean deleteCourse(int id) {
        return courseRepository.deleteById(id);
    }

    /**
     * Get total course count
     */
    public int getCourseCount() {
        return courseRepository.count();
    }

    /**
     * Check if course exists
     */
    public boolean courseExists(int id) {
        return courseRepository.existsById(id);
    }
}
