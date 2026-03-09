package model;

import enums.Category;
import java.util.*;

/**
 * Represents a course with a name, credit hours, and a category-based grading structure.
 * Assignments are organized by category for weighted grade calculation.
 */
public class Course {
    private final String courseName;
    private final int creditHours;
    private final Map<Category, List<Assignment>> assignmentsByCategory;

    public Course(String courseName, int creditHours) {
        if (creditHours <= 0) {
            throw new IllegalArgumentException("Credit hours must be positive");
        }
        this.courseName = courseName;
        this.creditHours = creditHours;
        this.assignmentsByCategory = new EnumMap<>(Category.class);
    }

    public String getCourseName() { return courseName; }
    public int getCreditHours() { return creditHours; }

    /**
     * Adds an assignment to this course under the appropriate category.
     */
    public void addAssignment(Assignment assignment) {
        Category cat = Category.fromString(assignment.getCategory());
        assignmentsByCategory.computeIfAbsent(cat, k -> new ArrayList<>()).add(assignment);
    }

    /**
     * Returns all assignments for a given category, or empty list if none exist.
     */
    public List<Assignment> getAssignments(Category category) {
        return assignmentsByCategory.getOrDefault(category, Collections.emptyList());
    }

    /**
     * Returns the set of categories that have at least one assignment.
     */
    public Set<Category> getActiveCategories() {
        return Collections.unmodifiableSet(assignmentsByCategory.keySet());
    }

    /**
     * Returns all assignments across all categories.
     */
    public Map<Category, List<Assignment>> getAllAssignments() {
        return Collections.unmodifiableMap(assignmentsByCategory);
    }

    @Override
    public String toString() {
        return String.format("%s (%d credits)", courseName, creditHours);
    }
}
