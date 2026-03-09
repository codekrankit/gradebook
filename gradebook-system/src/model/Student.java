package model;

import java.util.*;

/**
 * Represents a student with an ID, name, and enrolled courses.
 */
public class Student {
    private final String studentId;
    private final String name;
    private final Map<String, Course> courses; // courseName -> Course

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.courses = new LinkedHashMap<>();
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }

    /**
     * Enrolls this student in a course.
     */
    public void enrollInCourse(Course course) {
        if (courses.containsKey(course.getCourseName())) {
            throw new IllegalArgumentException("Student already enrolled in " + course.getCourseName());
        }
        courses.put(course.getCourseName(), course);
    }

    /**
     * Returns the course by name, or null if not enrolled.
     */
    public Course getCourse(String courseName) {
        return courses.get(courseName);
    }

    /**
     * Returns all enrolled courses.
     */
    public Collection<Course> getCourses() {
        return Collections.unmodifiableCollection(courses.values());
    }

    @Override
    public String toString() {
        return String.format("%s (%s)", name, studentId);
    }
}
