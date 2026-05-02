package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

/**
 * Service class containing business logic for Student management.
 */
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService() {
        this.studentRepository = new StudentRepository();
    }

    /**
     * Add a new student
     */
    public Student addStudent(String firstName, String lastName, String email, String batch) 
            throws InvalidInputException {
        // Validate inputs
        InputValidator.validateRequiredField(firstName, "First Name");
        InputValidator.validateRequiredField(lastName, "Last Name");
        InputValidator.validateRequiredField(batch, "Batch");

        if (email != null && !email.trim().isEmpty() && !InputValidator.isValidEmail(email)) {
            throw new InvalidInputException("Invalid email format.");
        }

        // Generate ID and create student
        int studentId = IdGenerator.getNextStudentId();
        Student student = new Student(studentId, firstName, lastName, email, batch);
        
        studentRepository.save(student);
        return student;
    }

    /**
     * Method overloading - Add student without email
     */
    public Student addStudent(String firstName, String lastName, String batch) 
            throws InvalidInputException {
        return addStudent(firstName, lastName, null, batch);
    }

    /**
     * Get all students
     */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Get all active students
     */
    public List<Student> getAllActiveStudents() {
        return studentRepository.findAllActive();
    }

    /**
     * Search for a student by ID
     */
    public Student getStudentById(int id) throws EntityNotFoundException {
        Student student = studentRepository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student", id);
        }
        return student;
    }

    /**
     * Update student information
     */
    public Student updateStudent(int id, String firstName, String lastName, String email, String batch) 
            throws EntityNotFoundException, InvalidInputException {
        Student student = getStudentById(id);
        
        // Validate inputs
        if (firstName != null && !firstName.trim().isEmpty()) {
            student.setFirstName(firstName);
        }
        if (lastName != null && !lastName.trim().isEmpty()) {
            student.setLastName(lastName);
        }
        if (email != null && !email.trim().isEmpty()) {
            if (!InputValidator.isValidEmail(email)) {
                throw new InvalidInputException("Invalid email format.");
            }
            student.setEmail(email);
        }
        if (batch != null && !batch.trim().isEmpty()) {
            student.setBatch(batch);
        }

        studentRepository.update(student);
        return student;
    }

    /**
     * Deactivate a student (soft delete)
     */
    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student student = getStudentById(id);
        student.setActive(false);
        studentRepository.update(student);
    }

    /**
     * Activate a student
     */
    public void activateStudent(int id) throws EntityNotFoundException {
        Student student = getStudentById(id);
        student.setActive(true);
        studentRepository.update(student);
    }

    /**
     * Delete a student permanently
     */
    public boolean deleteStudent(int id) {
        return studentRepository.deleteById(id);
    }

    /**
     * Get total student count
     */
    public int getStudentCount() {
        return studentRepository.count();
    }

    /**
     * Check if student exists
     */
    public boolean studentExists(int id) {
        return studentRepository.existsById(id);
    }
}
