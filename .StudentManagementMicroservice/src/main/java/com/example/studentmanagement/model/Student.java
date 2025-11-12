package com.example.studentmanagement.model;

public class Student {
    private String name;
    private String course;
    private double requestedScholarshipAmount;
    private String approvedBy;

    public Student() {}

    public Student(String name, String course, double requestedScholarshipAmount) {
        this.name = name;
        this.course = course;
        this.requestedScholarshipAmount = requestedScholarshipAmount;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public double getRequestedScholarshipAmount() { return requestedScholarshipAmount; }
    public void setRequestedScholarshipAmount(double requestedScholarshipAmount) { this.requestedScholarshipAmount = requestedScholarshipAmount; }

    public String getApprovedBy() { return approvedBy; }
    public void setApprovedBy(String approvedBy) { this.approvedBy = approvedBy; }
}
