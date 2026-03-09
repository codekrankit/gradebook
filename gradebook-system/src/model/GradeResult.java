package model;

import enums.LetterGrade;

/**
 * Value object holding the result of a grade calculation for a course.
 * Contains both the percentage and the corresponding letter grade.
 */
public class GradeResult {
    private final double percentage;
    private final LetterGrade letterGrade;

    public GradeResult(double percentage, LetterGrade letterGrade) {
        this.percentage = percentage;
        this.letterGrade = letterGrade;
    }

    public double getPercentage() { return percentage; }
    public LetterGrade getLetterGrade() { return letterGrade; }

    @Override
    public String toString() {
        return String.format("%.2f%% (%s)", percentage, letterGrade);
    }
}
