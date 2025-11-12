package com.example.loanapproval;

public class LoanApprovalDemo {
    public static void main(String[] args) {
        Approver manager = new Manager();
        Approver seniorManager = new SeniorManager();
        Approver director = new Director();

        manager.setNextApprover(seniorManager);
        seniorManager.setNextApprover(director);

        LoanRequest smallLoan = new LoanRequest("Alice", 800);
        LoanRequest mediumLoan = new LoanRequest("Bob", 8000);
        LoanRequest largeLoan = new LoanRequest("Charlie", 50000);
        LoanRequest tooLargeLoan = new LoanRequest("David", 150000);

        manager.processLoan(smallLoan);
        manager.processLoan(mediumLoan);
        manager.processLoan(largeLoan);
        manager.processLoan(tooLargeLoan);
    }
}
