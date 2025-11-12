package com.example.singleton;

public class DatabaseConnection {

    // Volatile instance ensures visibility among threads
    private static volatile DatabaseConnection instance;

    // Private constructor to prevent direct instantiation
    private DatabaseConnection() {
        System.out.println("Connection instance created.");
    }

    // Public method to get the single instance (Thread-safe)
    public static DatabaseConnection getConnection() {
        if (instance == null) { // First check (no locking)
            synchronized (DatabaseConnection.class) {
                if (instance == null) { // Second check (with locking)
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }

    // Example method to simulate database operations
    public void query(String sql) {
        System.out.println("Executing query: " + sql);
    }
}
