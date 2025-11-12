package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;

public class Director extends ApprovalHandler {
    @Override
    public void approve(Student student) {
        if (student.getRequestedScholarshipAmount() > 10000) {
            student.setApprovedBy("Director");
        }
    }
}
