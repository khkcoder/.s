package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.ApprovalChainConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private ApprovalChainConfig approvalChainConfig;

    @PostMapping("/approve")
    public Student approveStudent(@RequestBody Student student) {
        approvalChainConfig.getChain().approve(student);
        return student;
    }
}
