package com.example.student;

import java.util.List;

/**
 * GradeCalculator class - responsible for calculating average and grade.
 */
public class GradeCalculator {

    public double calculateAverage(List<Integer> marks) {
        if (marks == null || marks.isEmpty()) return 0.0;
        double sum = 0;
        for (int m : marks) {
            sum += m;
        }
        return sum / marks.size();
    }

    public String findGrade(double average) {
        if (average >= 90) return "A";
        else if (average >= 75) return "B";
        else if (average >= 60) return "C";
        else if (average >= 40) return "D";
        else return "F";
    }
}
