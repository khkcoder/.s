package com.example.loanapproval;

public class LoanRequest {
    private String applicantName;
    private double amount;

    public LoanRequest(String applicantName, double amount) {
        this.applicantName = applicantName;
        this.amount = amount;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public double getAmount() {
        return amount;
    }
}
