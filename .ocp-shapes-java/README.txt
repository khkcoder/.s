Open/Closed Principle Example (OCP)
==================================

This project demonstrates the Open/Closed Principle using Java classes for different shapes.

Structure:
  com/example/shapes/
    Shape.java      - abstract base class
    Circle.java     - implements calculateArea()
    Square.java     - implements calculateArea()
    Triangle.java   - new shape added without modifying existing classes
    ShapeDemo.java  - demo main program

How to Run:
1. Compile:  javac com/example/shapes/*.java
2. Run:      java com.example.shapes.ShapeDemo

Expected Output:
  Circle (radius = 5.0) Area = 78.53981633974483
  Square (side = 4.0) Area = 16.0
  Triangle (base = 6.0, height = 3.0) Area = 9.0
