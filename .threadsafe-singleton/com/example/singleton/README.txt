# Singleton Pattern for Multithreading (Java)

## Description
This example demonstrates a thread-safe Singleton pattern using double-checked locking in Java.

## Files
- ThreadSafeSingleton.java → Singleton class
- SingletonTest.java → Test class to demonstrate multithreaded access

## How to Run
1. Open terminal in this folder.
2. Compile all files:
   javac com/example/singleton/*.java
3. Run the demo:
   java com.example.singleton.SingletonTest

## Expected Output
Singleton instance created.
Hello from Singleton! Thread: Thread-1
Hello from Singleton! Thread: Thread-2
Hello from Singleton! Thread: Thread-3

(Note: Singleton instance created only once even with multiple threads.)
