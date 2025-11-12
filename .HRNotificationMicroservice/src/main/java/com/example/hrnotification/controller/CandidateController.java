package com.example.hrnotification.controller;

import com.example.hrnotification.model.Candidate;
import com.example.hrnotification.service.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/candidates")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    @PostMapping
    public String addCandidate(@RequestBody Candidate candidate) {
        candidateService.addCandidate(candidate);
        return "Notification sent for candidate: " + candidate.getName();
    }
}