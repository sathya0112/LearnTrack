package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository class for managing Student data storage.
 * Uses ArrayList for in-memory storage.
 */
public class StudentRepository {
    // ArrayList to store students (in-memory storage)
    private List<Student> students;

    public StudentRepository() {
        this.students = new ArrayList<>();
    }

    /**
     * Add a new student to the repository
     */
    public void save(Student student) {
        students.add(student);
    }

    /**
     * Find a student by ID
     */
    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    /**
     * Get all students
     */
    public List<Student> findAll() {
        return new ArrayList<>(students); // Return a copy to prevent external modification
    }

    /**
     * Get all active students
     */
    public List<Student> findAllActive() {
        List<Student> activeStudents = new ArrayList<>();
        for (Student student : students) {
            if (student.isActive()) {
                activeStudents.add(student);
            }
        }
        return activeStudents;
    }

    /**
     * Update an existing student
     */
    public boolean update(Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == updatedStudent.getId()) {
                students.set(i, updatedStudent);
                return true;
            }
        }
        return false;
    }

    /**
     * Delete a student by ID
     */
    public boolean deleteById(int id) {
        return students.removeIf(student -> student.getId() == id);
    }

    /**
     * Get the total count of students
     */
    public int count() {
        return students.size();
    }

    /**
     * Check if a student exists by ID
     */
    public boolean existsById(int id) {
        return findById(id) != null;
    }
}
