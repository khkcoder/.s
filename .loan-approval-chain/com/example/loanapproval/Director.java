package com.example.loanapproval;

public class Director extends Approver {
    @Override
    public void processLoan(LoanRequest request) {
        if (request.getAmount() <= 100000) {
            System.out.println("Director approved loan for " + request.getApplicantName() +
                               " of amount $" + request.getAmount());
        } else {
            System.out.println("Loan request for $" + request.getAmount() + " requires a board meeting!");
        }
    }
}
