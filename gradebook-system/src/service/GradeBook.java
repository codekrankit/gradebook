package service;

import enums.Category;
import model.*;
import util.GradeCalculator;
import java.util.*;

/**
 * Central service class that manages students, courses, and grade operations.
 * Acts as the facade for all gradebook operations.
 * 
 * Design patterns used:
 * - Facade: Provides a simplified interface to the gradebook subsystem
 * - Repository: Manages student storage and retrieval
 */
public class GradeBook {
    private final Map<String, Student> students; // studentId -> Student

    public GradeBook() {
        this.students = new LinkedHashMap<>();
    }

    // ==================== Student Management ====================

    /**
     * Adds a new student to the gradebook.
     */
    public void addStudent(String studentId, String name) {
        if (students.containsKey(studentId)) {
            throw new IllegalArgumentException("Student " + studentId + " already exists");
        }
        students.put(studentId, new Student(studentId, name));
    }

    /**
     * Retrieves a student by ID.
     * @throws IllegalArgumentException if student not found
     */
    public Student getStudent(String studentId) {
        Student student = students.get(studentId);
        if (student == null) {
            throw new IllegalArgumentException("Student not found: " + studentId);
        }
        return student;
    }

    // ==================== Course Enrollment ====================

    /**
     * Enrolls a student in a new course.
     */
    public void enrollInCourse(String studentId, String courseName, int creditHours) {
        Student student = getStudent(studentId);
        Course course = new Course(courseName, creditHours);
        student.enrollInCourse(course);
    }

    // ==================== Assignment Management ====================

    /**
     * Adds an assignment to a student's course.
     */
    public void addAssignment(String studentId, String courseName, Assignment assignment) {
        Student student = getStudent(studentId);
        Course course = student.getCourse(courseName);
        if (course == null) {
            throw new IllegalArgumentException("Student " + studentId + " is not enrolled in " + courseName);
        }
        course.addAssignment(assignment);
    }

    // ==================== Grade Queries ====================

    /**
     * Gets the average for a specific category in a student's course.
     */
    public double getCategoryAverage(String studentId, String courseName, Category category) {
        Course course = getStudentCourse(studentId, courseName);
        return GradeCalculator.getCategoryAverage(course, category);
    }

    /**
     * Gets the final percentage and letter grade for a student's course.
     */
    public GradeResult getCourseGrade(String studentId, String courseName) {
        Course course = getStudentCourse(studentId, courseName);
        return GradeCalculator.getCourseGrade(course);
    }

    /**
     * Calculates cumulative GPA for a student across all courses.
     */
    public double calculateGPA(String studentId) {
        Student student = getStudent(studentId);
        return GradeCalculator.calculateGPA(student);
    }

    /**
     * Generates a formatted transcript for a student.
     */
    public String generateTranscript(String studentId) {
        Student student = getStudent(studentId);
        return GradeCalculator.generateTranscript(student);
    }

    // ==================== Internal Helpers ====================

    private Course getStudentCourse(String studentId, String courseName) {
        Student student = getStudent(studentId);
        Course course = student.getCourse(courseName);
        if (course == null) {
            throw new IllegalArgumentException("Student " + studentId + " is not enrolled in " + courseName);
        }
        return course;
    }
}
