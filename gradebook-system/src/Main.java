import enums.Category;
import model.*;
import service.GradeBook;

/**
 * Demonstrates the GradeBook system with 3 students enrolled in 2-3 courses
 * with varying assignments across weighted categories.
 */
public class Main {
    public static void main(String[] args) {
        GradeBook gradeBook = new GradeBook();

        // ==================== Add Students ====================
        gradeBook.addStudent("S001", "Alice Johnson");
        gradeBook.addStudent("S002", "Bob Smith");
        gradeBook.addStudent("S003", "Carol Davis");

        // ==================== Enroll in Courses ====================
        // Alice: 3 courses
        gradeBook.enrollInCourse("S001", "CS101", 3);
        gradeBook.enrollInCourse("S001", "MATH201", 4);
        gradeBook.enrollInCourse("S001", "ENG102", 3);

        // Bob: 2 courses
        gradeBook.enrollInCourse("S002", "CS101", 3);
        gradeBook.enrollInCourse("S002", "MATH201", 4);

        // Carol: 2 courses
        gradeBook.enrollInCourse("S003", "CS101", 3);
        gradeBook.enrollInCourse("S003", "ENG102", 3);

        // ==================== Add Assignments ====================
        // --- Alice's CS101 assignments ---
        gradeBook.addAssignment("S001", "CS101", new Assignment("HW1", 85, 100, "HOMEWORK"));
        gradeBook.addAssignment("S001", "CS101", new Assignment("HW2", 90, 100, "HOMEWORK"));
        gradeBook.addAssignment("S001", "CS101", new Assignment("Quiz1", 18, 20, "QUIZZES"));
        gradeBook.addAssignment("S001", "CS101", new Assignment("Midterm", 78, 100, "MIDTERM"));
        gradeBook.addAssignment("S001", "CS101", new Assignment("Final", 88, 100, "FINAL_EXAM"));

        // --- Alice's MATH201 assignments (missing QUIZZES — edge case: category excluded) ---
        gradeBook.addAssignment("S001", "MATH201", new Assignment("HW1", 70, 100, "HOMEWORK"));
        gradeBook.addAssignment("S001", "MATH201", new Assignment("HW2", 65, 100, "HOMEWORK"));
        gradeBook.addAssignment("S001", "MATH201", new Assignment("Midterm", 72, 100, "MIDTERM"));
        gradeBook.addAssignment("S001", "MATH201", new Assignment("Final", 80, 100, "FINAL_EXAM"));

        // --- Alice's ENG102 assignments ---
        gradeBook.addAssignment("S001", "ENG102", new Assignment("Essay1", 92, 100, "HOMEWORK"));
        gradeBook.addAssignment("S001", "ENG102", new Assignment("Quiz1", 15, 20, "QUIZZES"));
        gradeBook.addAssignment("S001", "ENG102", new Assignment("Quiz2", 19, 20, "QUIZZES"));
        gradeBook.addAssignment("S001", "ENG102", new Assignment("Midterm", 85, 100, "MIDTERM"));
        gradeBook.addAssignment("S001", "ENG102", new Assignment("Final", 91, 100, "FINAL_EXAM"));

        // --- Bob's CS101 assignments (missing FINAL_EXAM — edge case: scored as zero) ---
        gradeBook.addAssignment("S002", "CS101", new Assignment("HW1", 95, 100, "HOMEWORK"));
        gradeBook.addAssignment("S002", "CS101", new Assignment("HW2", 88, 100, "HOMEWORK"));
        gradeBook.addAssignment("S002", "CS101", new Assignment("Quiz1", 16, 20, "QUIZZES"));
        gradeBook.addAssignment("S002", "CS101", new Assignment("Midterm", 82, 100, "MIDTERM"));
        // No FINAL_EXAM — category excluded from calculation

        // --- Bob's MATH201 assignments ---
        gradeBook.addAssignment("S002", "MATH201", new Assignment("HW1", 90, 100, "HOMEWORK"));
        gradeBook.addAssignment("S002", "MATH201", new Assignment("Quiz1", 17, 20, "QUIZZES"));
        gradeBook.addAssignment("S002", "MATH201", new Assignment("Quiz2", 19, 20, "QUIZZES"));
        gradeBook.addAssignment("S002", "MATH201", new Assignment("Midterm", 88, 100, "MIDTERM"));
        gradeBook.addAssignment("S002", "MATH201", new Assignment("Final", 92, 100, "FINAL_EXAM"));

        // --- Carol's CS101 assignments ---
        gradeBook.addAssignment("S003", "CS101", new Assignment("HW1", 60, 100, "HOMEWORK"));
        gradeBook.addAssignment("S003", "CS101", new Assignment("HW2", 55, 100, "HOMEWORK"));
        gradeBook.addAssignment("S003", "CS101", new Assignment("Quiz1", 12, 20, "QUIZZES"));
        gradeBook.addAssignment("S003", "CS101", new Assignment("Midterm", 65, 100, "MIDTERM"));
        gradeBook.addAssignment("S003", "CS101", new Assignment("Final", 58, 100, "FINAL_EXAM"));

        // --- Carol's ENG102 assignments (only HOMEWORK and FINAL — partial categories) ---
        gradeBook.addAssignment("S003", "ENG102", new Assignment("Essay1", 88, 100, "HOMEWORK"));
        gradeBook.addAssignment("S003", "ENG102", new Assignment("Essay2", 92, 100, "HOMEWORK"));
        gradeBook.addAssignment("S003", "ENG102", new Assignment("Final", 85, 100, "FINAL_EXAM"));

        // ==================== Generate Transcripts ====================
        System.out.println(gradeBook.generateTranscript("S001"));
        System.out.println(gradeBook.generateTranscript("S002"));
        System.out.println(gradeBook.generateTranscript("S003"));

        // ==================== Individual Queries ====================
        System.out.println("--- Individual Queries ---");
        System.out.printf("Alice CS101 Homework Avg: %.2f%%\n",
            gradeBook.getCategoryAverage("S001", "CS101", Category.HOMEWORK));
        System.out.printf("Bob CS101 Course Grade: %s\n",
            gradeBook.getCourseGrade("S002", "CS101"));
        System.out.printf("Carol Cumulative GPA: %.2f\n",
            gradeBook.calculateGPA("S003"));
    }
}
