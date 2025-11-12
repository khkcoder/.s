package com.example.hrnotification.observer;

import com.example.hrnotification.model.Candidate;
import java.util.ArrayList;
import java.util.List;

public class CandidateSubject {
    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers(Candidate candidate) {
        for (Observer observer : observers) {
            observer.update(candidate);
        }
    }
}