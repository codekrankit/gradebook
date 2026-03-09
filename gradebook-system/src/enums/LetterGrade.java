package enums;

/**
 * Enum representing letter grades with their corresponding GPA points.
 * Provides mapping from percentage scores to letter grades.
 */
public enum LetterGrade {
    A(4.0),
    B(3.0),
    C(2.0),
    D(1.0),
    F(0.0);

    private final double gpaPoints;

    LetterGrade(double gpaPoints) {
        this.gpaPoints = gpaPoints;
    }

    public double getGpaPoints() {
        return gpaPoints;
    }

    /**
     * Determines the letter grade based on a percentage score.
     * A: 90-100, B: 80-89, C: 70-79, D: 60-69, F: below 60
     */
    public static LetterGrade fromPercentage(double percentage) {
        if (percentage >= 90) return A;
        if (percentage >= 80) return B;
        if (percentage >= 70) return C;
        if (percentage >= 60) return D;
        return F;
    }
}
