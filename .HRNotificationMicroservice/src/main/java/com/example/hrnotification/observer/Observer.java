package com.example.hrnotification.observer;

import com.example.hrnotification.model.Candidate;

public interface Observer {
    void update(Candidate candidate);
}