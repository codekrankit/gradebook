package enums;

/**
 * Enum representing grading categories with their respective weights.
 * Weights must total 100% across all categories used in a course.
 */
public enum Category {
    HOMEWORK(0.20),
    QUIZZES(0.20),
    MIDTERM(0.25),
    FINAL_EXAM(0.35);

    private final double weight;

    Category(double weight) {
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    /**
     * Returns the category matching the given name (case-insensitive).
     */
    public static Category fromString(String name) {
        return Category.valueOf(name.toUpperCase());
    }
}
