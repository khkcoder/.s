Composite Pattern - Employee / Manager Example (Java)
=====================================================

Description:
- Demonstrates the Composite design pattern where both individual employees (leaves)
  and managers (composites) implement the same Employee interface and can be treated uniformly.
- Manager can contain subordinates (Employee objects), which can be either IndividualEmployee
  or other Manager instances.

Files:
- Employee.java            -> Component interface
- IndividualEmployee.java  -> Leaf implementation
- Manager.java             -> Composite implementation
- CompositeDemo.java       -> Demo program to build and display hierarchy

How to compile & run:
1. Compile:
   javac com/example/composite/*.java
2. Run:
   java com.example.composite.CompositeDemo

Expected output (example):
Organization Structure:
+ Frank [Head of Engineering] Salary: 120000.0
    + Eve [Engineering Manager] Salary: 90000.0
        - Alice [Developer] Salary: 70000.0
        - Bob [Developer] Salary: 68000.0
        - Diana [QA Engineer] Salary: 60000.0
    - Charlie [Developer] Salary: 65000.0

Total salary under Frank: 483000.0

Traversing using Employee interface:
+ Frank [Head of Engineering] Salary: 120000.0
    + Eve [Engineering Manager] Salary: 90000.0
        - Alice [Developer] Salary: 70000.0
        - Bob [Developer] Salary: 68000.0
        - Diana [QA Engineer] Salary: 60000.0
    - Charlie [Developer] Salary: 65000.0
