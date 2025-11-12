# Singleton Pattern - LoggerService Example

## Description
This example demonstrates a simple Singleton design pattern for a LoggerService class in Java.
Only one instance of LoggerService can exist.

## Files
- LoggerService.java → Singleton class with synchronized getInstance() method
- LoggerDemo.java → Demonstrates Singleton behavior

## How to Run
1. Open terminal in this folder.
2. Compile all files:
   javac com/example/logger/*.java
3. Run the demo:
   java com.example.logger.LoggerDemo

## Expected Output
LoggerService instance created at: <timestamp>
[timestamp] [LOG] Application started
[timestamp] [LOG] Another component writing to log
Both logger1 and logger2 refer to the SAME instance!
