package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;

public abstract class ApprovalHandler {
    protected ApprovalHandler nextHandler;

    public void setNextHandler(ApprovalHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void approve(Student student);
}
