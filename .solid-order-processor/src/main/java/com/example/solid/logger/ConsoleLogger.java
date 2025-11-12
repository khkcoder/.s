package com.example.solid.logger;

import com.example.solid.interfaces.ILogger;

public class ConsoleLogger implements ILogger {

    @Override
    public void info(String message) {
        System.out.println("[INFO] " + message);
    }

    @Override
    public void error(String message) {
        System.err.println("[ERROR] " + message);
    }
}
