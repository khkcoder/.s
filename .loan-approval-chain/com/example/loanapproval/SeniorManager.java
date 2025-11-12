package com.example.loanapproval;

public class SeniorManager extends Approver {
    @Override
    public void processLoan(LoanRequest request) {
        if (request.getAmount() <= 10000) {
            System.out.println("Senior Manager approved loan for " + request.getApplicantName() +
                               " of amount $" + request.getAmount());
        } else if (nextApprover != null) {
            nextApprover.processLoan(request);
        }
    }
}
