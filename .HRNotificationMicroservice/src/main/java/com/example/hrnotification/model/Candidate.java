package com.example.hrnotification.model;

public class Candidate {
    private String name;
    private String email;

    public Candidate(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
}