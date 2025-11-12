package com.example.singleton;

public class SingletonDemo {
    public static void main(String[] args) {
        // Two threads trying to get the connection simultaneously
        Thread t1 = new Thread(() -> {
            DatabaseConnection conn1 = DatabaseConnection.getConnection();
            conn1.query("SELECT * FROM users");
        });

        Thread t2 = new Thread(() -> {
            DatabaseConnection conn2 = DatabaseConnection.getConnection();
            conn2.query("SELECT * FROM orders");
        });

        t1.start();
        t2.start();

        // Join threads to ensure main waits for them
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Validate both threads used same instance
        DatabaseConnection connA = DatabaseConnection.getConnection();
        DatabaseConnection connB = DatabaseConnection.getConnection();
        System.out.println("Same instance? " + (connA == connB));
    }
}
