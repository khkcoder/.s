Single Responsibility Principle (SRP) Example
=============================================

This project demonstrates SRP by separating responsibilities into different classes:
- Student.java: Stores student data (name, marks)
- GradeCalculator.java: Calculates average and determines grade
- StudentRepository.java: Saves student data to a file
- SRPDemo.java: Demonstration of all functionalities

How to Run:
1. Compile: javac com/example/student/*.java
2. Run: java com.example.student.SRPDemo

Expected Output:
  Student: Alice
  Marks: [85, 90, 78, 92]
  Average: 86.25
  Grade: B
  Student data saved successfully!

A file named "student_data.txt" will be created with the saved data.
