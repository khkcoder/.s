package com.example.student;

import java.io.FileWriter;
import java.io.IOException;

/**
 * StudentRepository (DataSaver) - responsible for saving student data to a file.
 */
public class StudentRepository {

    public void saveStudentData(Student student, double average, String grade) {
        try (FileWriter writer = new FileWriter("student_data.txt", true)) {
            writer.write("Name: " + student.getName() + 
                         ", Marks: " + student.getMarks() +
                         ", Average: " + average +
                         ", Grade: " + grade + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
