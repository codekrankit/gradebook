package util;

import enums.Category;
import enums.LetterGrade;
import model.*;
import java.util.*;

/**
 * Utility class for grade calculations.
 * Handles category averages, weighted course grades, and GPA computation.
 * 
 * Edge cases handled:
 * - Missing assignments are scored as zero
 * - Categories with no assignments are excluded from final grade calculation
 * - Weight is redistributed proportionally among active categories
 */
public final class GradeCalculator {

    private GradeCalculator() {} // Utility class, no instantiation

    /**
     * Calculates the average percentage for a specific category in a course.
     * If no assignments exist for the category, returns 0.0 (treated as missing = zero).
     */
    public static double getCategoryAverage(Course course, Category category) {
        List<Assignment> assignments = course.getAssignments(category);
        if (assignments.isEmpty()) {
            return 0.0;
        }
        double totalEarned = 0;
        double totalPossible = 0;
        for (Assignment a : assignments) {
            totalEarned += a.getPointsEarned();
            totalPossible += a.getPointsPossible();
        }
        return (totalEarned / totalPossible) * 100.0;
    }

    /**
     * Calculates the final weighted course grade.
     * Categories with no assignments are excluded, and remaining weights
     * are normalized to sum to 1.0.
     */
    public static GradeResult getCourseGrade(Course course) {
        Set<Category> activeCategories = course.getActiveCategories();

        if (activeCategories.isEmpty()) {
            return new GradeResult(0.0, LetterGrade.F);
        }

        // Calculate total weight of active categories for normalization
        double totalActiveWeight = 0;
        for (Category cat : activeCategories) {
            totalActiveWeight += cat.getWeight();
        }

        // Weighted sum of category averages (normalized)
        double weightedSum = 0;
        for (Category cat : activeCategories) {
            double categoryAvg = getCategoryAverage(course, cat);
            double normalizedWeight = cat.getWeight() / totalActiveWeight;
            weightedSum += categoryAvg * normalizedWeight;
        }

        LetterGrade letter = LetterGrade.fromPercentage(weightedSum);
        return new GradeResult(weightedSum, letter);
    }

    /**
     * Calculates cumulative GPA across all enrolled courses for a student.
     * GPA = sum(gradePoints * creditHours) / sum(creditHours)
     */
    public static double calculateGPA(Student student) {
        double totalQualityPoints = 0;
        int totalCreditHours = 0;

        for (Course course : student.getCourses()) {
            GradeResult result = getCourseGrade(course);
            int credits = course.getCreditHours();
            totalQualityPoints += result.getLetterGrade().getGpaPoints() * credits;
            totalCreditHours += credits;
        }

        if (totalCreditHours == 0) {
            return 0.0;
        }
        return totalQualityPoints / totalCreditHours;
    }

    /**
     * Generates a formatted transcript for a student showing all courses,
     * grades, and cumulative GPA.
     */
    public static String generateTranscript(Student student) {
        StringBuilder sb = new StringBuilder();
        sb.append("==============================================\n");
        sb.append(String.format("  TRANSCRIPT: %s (%s)\n", student.getName(), student.getStudentId()));
        sb.append("==============================================\n\n");

        for (Course course : student.getCourses()) {
            GradeResult result = getCourseGrade(course);
            sb.append(String.format("Course: %s (%d credits)\n", course.getCourseName(), course.getCreditHours()));
            sb.append("----------------------------------------------\n");

            // Show category breakdown
            for (Category cat : Category.values()) {
                List<Assignment> assignments = course.getAssignments(cat);
                if (!assignments.isEmpty()) {
                    double avg = getCategoryAverage(course, cat);
                    sb.append(String.format("  %-12s (%.0f%%): %.2f%% avg\n", cat.name(), cat.getWeight() * 100, avg));
                    for (Assignment a : assignments) {
                        sb.append(String.format("    - %s: %.1f/%.1f\n", a.getName(), a.getPointsEarned(), a.getPointsPossible()));
                    }
                }
            }

            sb.append(String.format("  Final Grade: %s\n\n", result));
        }

        double gpa = calculateGPA(student);
        sb.append("==============================================\n");
        sb.append(String.format("  Cumulative GPA: %.2f\n", gpa));
        sb.append("==============================================\n");
        return sb.toString();
    }
}
