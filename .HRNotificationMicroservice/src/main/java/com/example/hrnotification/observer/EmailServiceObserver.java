package com.example.hrnotification.observer;

import com.example.hrnotification.model.Candidate;

public class EmailServiceObserver implements Observer {
    @Override
    public void update(Candidate candidate) {
        System.out.println("[Email Service] Sending email to " + candidate.getEmail() + 
            ": You have been selected for an interview.");
    }
}