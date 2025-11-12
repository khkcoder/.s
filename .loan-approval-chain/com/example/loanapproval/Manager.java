package com.example.loanapproval;

public class Manager extends Approver {
    @Override
    public void processLoan(LoanRequest request) {
        if (request.getAmount() <= 1000) {
            System.out.println("Manager approved loan for " + request.getApplicantName() +
                               " of amount $" + request.getAmount());
        } else if (nextApprover != null) {
            nextApprover.processLoan(request);
        }
    }
}
