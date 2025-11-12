Loan Approval System - Chain of Responsibility Pattern
======================================================

Files Included:
- Approver.java           : Abstract handler
- Manager.java            : Concrete handler (approves <= $1,000)
- SeniorManager.java      : Concrete handler (approves <= $10,000)
- Director.java           : Concrete handler (approves <= $100,000)
- LoanRequest.java        : Represents a loan application
- LoanApprovalDemo.java   : Main demo class

Compilation:
    javac com/example/loanapproval/*.java

Execution:
    java com.example.loanapproval.LoanApprovalDemo

Expected Output:
    Manager approved loan for Alice of amount $800
    Senior Manager approved loan for Bob of amount $8000
    Director approved loan for Charlie of amount $50000
    Loan request for $150000 requires a board meeting!
