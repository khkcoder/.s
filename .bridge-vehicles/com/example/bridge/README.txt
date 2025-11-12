Bridge Pattern - Produce and Assemble Vehicles (Java)
====================================================

Structure:
  com/example/bridge/
    Workshop.java           - Implementor interface
    ProduceWorkshop.java    - Concrete Implementor (produce facility)
    AssembleWorkshop.java   - Concrete Implementor (assembly facility)
    Vehicle.java            - Abstraction
    Car.java                - Refined Abstraction
    Bike.java               - Refined Abstraction
    BridgeDemo.java         - Demo main class

How to run:
  1. Compile:
     javac com/example/bridge/*.java
  2. Run:
     java com.example.bridge.BridgeDemo

Expected output (example):
  Car -> Produced at Factory A
  Assembled at Assembly Line 1
  Bike -> Produced at Factory A
  Assembled at Assembly Line 1
  Car -> Produced at Factory B
  Assembled at Assembly Line 2
