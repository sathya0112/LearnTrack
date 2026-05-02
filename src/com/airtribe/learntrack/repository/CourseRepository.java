package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository class for managing Course data storage.
 * Uses ArrayList for in-memory storage.
 */
public class CourseRepository {
    // ArrayList to store courses (in-memory storage)
    private List<Course> courses;

    public CourseRepository() {
        this.courses = new ArrayList<>();
    }

    /**
     * Add a new course to the repository
     */
    public void save(Course course) {
        courses.add(course);
    }

    /**
     * Find a course by ID
     */
    public Course findById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }

    /**
     * Get all courses
     */
    public List<Course> findAll() {
        return new ArrayList<>(courses); // Return a copy to prevent external modification
    }

    /**
     * Get all active courses
     */
    public List<Course> findAllActive() {
        List<Course> activeCourses = new ArrayList<>();
        for (Course course : courses) {
            if (course.isActive()) {
                activeCourses.add(course);
            }
        }
        return activeCourses;
    }

    /**
     * Update an existing course
     */
    public boolean update(Course updatedCourse) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId() == updatedCourse.getId()) {
                courses.set(i, updatedCourse);
                return true;
            }
        }
        return false;
    }

    /**
     * Delete a course by ID
     */
    public boolean deleteById(int id) {
        return courses.removeIf(course -> course.getId() == id);
    }

    /**
     * Get the total count of courses
     */
    public int count() {
        return courses.size();
    }

    /**
     * Check if a course exists by ID
     */
    public boolean existsById(int id) {
        return findById(id) != null;
    }
}
