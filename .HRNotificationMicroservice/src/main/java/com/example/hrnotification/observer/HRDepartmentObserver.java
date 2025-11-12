package com.example.hrnotification.observer;

import com.example.hrnotification.model.Candidate;

public class HRDepartmentObserver implements Observer {
    @Override
    public void update(Candidate candidate) {
        System.out.println("[HR Department] Candidate " + candidate.getName() + 
            ": You have been selected for an interview.");
    }
}