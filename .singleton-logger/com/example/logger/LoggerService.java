package com.example.logger;

import java.time.LocalDateTime;

public class LoggerService {
    private static LoggerService instance;

    private LoggerService() {
        System.out.println("LoggerService instance created at: " + LocalDateTime.now());
    }

    public static synchronized LoggerService getInstance() {
        if (instance == null) {
            instance = new LoggerService();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println(LocalDateTime.now() + " [LOG] " + message);
    }
}
