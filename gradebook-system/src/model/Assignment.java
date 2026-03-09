package model;

/**
 * Represents a single assignment with a name, points earned, and points possible.
 * Immutable value object — once created, an assignment's data doesn't change.
 */
public class Assignment {
    private final String name;
    private final double pointsEarned;
    private final double pointsPossible;
    private final String category;

    public Assignment(String name, double pointsEarned, double pointsPossible, String category) {
        if (pointsPossible <= 0) {
            throw new IllegalArgumentException("Points possible must be positive");
        }
        if (pointsEarned < 0) {
            throw new IllegalArgumentException("Points earned cannot be negative");
        }
        this.name = name;
        this.pointsEarned = pointsEarned;
        this.pointsPossible = pointsPossible;
        this.category = category;
    }

    public String getName() { return name; }
    public double getPointsEarned() { return pointsEarned; }
    public double getPointsPossible() { return pointsPossible; }
    public String getCategory() { return category; }

    /**
     * Returns the percentage score for this assignment.
     */
    public double getPercentage() {
        return (pointsEarned / pointsPossible) * 100.0;
    }

    @Override
    public String toString() {
        return String.format("%s [%s]: %.1f/%.1f (%.1f%%)", name, category, pointsEarned, pointsPossible, getPercentage());
    }
}
