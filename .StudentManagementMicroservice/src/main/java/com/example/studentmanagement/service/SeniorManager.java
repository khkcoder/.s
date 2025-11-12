package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;

public class SeniorManager extends ApprovalHandler {
    @Override
    public void approve(Student student) {
        if (student.getRequestedScholarshipAmount() <= 10000) {
            student.setApprovedBy("Senior Manager");
        } else if (nextHandler != null) {
            nextHandler.approve(student);
        }
    }
}
