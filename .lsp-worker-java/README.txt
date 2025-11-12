Interface Segregation Principle (ISP) Example
=============================================

This project demonstrates ISP by splitting a large Worker interface
into smaller, specific interfaces.

Interfaces:
  - Workable: work()
  - Feedable: eat()
  - Restable: sleep()
  - Payable: getPaid()

Classes:
  - HumanWorker: implements Workable, Feedable, Restable, Payable
  - RobotWorker: implements Workable, Payable
  - ISPDemo: demonstrates functionality

How to Run:
1. Compile: javac com/example/worker/*.java
2. Run: java com.example.worker.ISPDemo

Expected Output:
  === Human Worker ===
  Human is working...
  Human is eating lunch...
  Human is sleeping...
  Human received salary.

  === Robot Worker ===
  Robot is assembling parts...
  Robot maintenance budget allocated.
