package com.example.hrnotification.service;

import com.example.hrnotification.model.Candidate;
import com.example.hrnotification.observer.*;

import org.springframework.stereotype.Service;

@Service
public class CandidateService {

    private CandidateSubject subject;

    public CandidateService() {
        subject = new CandidateSubject();
        subject.addObserver(new HRDepartmentObserver());
        subject.addObserver(new EmailServiceObserver());
    }

    public void addCandidate(Candidate candidate) {
        System.out.println("New candidate added: " + candidate.getName());
        subject.notifyObservers(candidate);
    }
}