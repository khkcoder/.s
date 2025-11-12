Singleton Design Pattern - Database Connection (Java)
=====================================================

Overview:
Implements the Singleton Pattern to ensure only one instance of DatabaseConnection
is created, even in a multi-threaded environment.

Features:
- Thread-safe with Double-Checked Locking
- Volatile instance for visibility across threads
- Demonstrates same instance access across threads

How to Run:
1. Compile all files:
   javac com/example/singleton/*.java
2. Run the demo:
   java com.example.singleton.SingletonDemo
