package com.example.student;

import java.util.Arrays;
import java.util.List;

public class SRPDemo {
    public static void main(String[] args) {
        // Create student data
        List<Integer> marks = Arrays.asList(85, 90, 78, 92);
        Student student = new Student("Alice", marks);

        // Calculate average and grade
        GradeCalculator calculator = new GradeCalculator();
        double average = calculator.calculateAverage(student.getMarks());
        String grade = calculator.findGrade(average);

        // Display results
        System.out.println("Student: " + student.getName());
        System.out.println("Marks: " + student.getMarks());
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);

        // Save data to file
        StudentRepository repo = new StudentRepository();
        repo.saveStudentData(student, average, grade);

        System.out.println("Student data saved successfully!");
    }
}
