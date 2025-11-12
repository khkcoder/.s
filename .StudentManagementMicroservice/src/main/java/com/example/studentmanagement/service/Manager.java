package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;

public class Manager extends ApprovalHandler {
    @Override
    public void approve(Student student) {
        if (student.getRequestedScholarshipAmount() <= 1000) {
            student.setApprovedBy("Manager");
        } else if (nextHandler != null) {
            nextHandler.approve(student);
        }
    }
}
