package com.example.singleton;

public class ThreadSafeSingleton {
    // Step 1: Private static variable to hold the single instance
    private static volatile ThreadSafeSingleton instance;

    // Step 2: Private constructor (prevents instantiation)
    private ThreadSafeSingleton() {
        System.out.println("Singleton instance created.");
    }

    // Step 3: Public method to provide access to the instance (Double-checked locking)
    public static ThreadSafeSingleton getInstance() {
        if (instance == null) {
            synchronized (ThreadSafeSingleton.class) {
                if (instance == null) {
                    instance = new ThreadSafeSingleton();
                }
            }
        }
        return instance;
    }

    // Step 4: Example method
    public void showMessage(String threadName) {
        System.out.println("Hello from Singleton! Thread: " + threadName);
    }
}
