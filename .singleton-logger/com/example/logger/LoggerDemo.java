package com.example.logger;

public class LoggerDemo {
    public static void main(String[] args) {
        LoggerService logger1 = LoggerService.getInstance();
        LoggerService logger2 = LoggerService.getInstance();

        logger1.log("Application started");
        logger2.log("Another component writing to log");

        if (logger1 == logger2) {
            System.out.println("Both logger1 and logger2 refer to the SAME instance!");
        } else {
            System.out.println("Different instances (Singleton failed)");
        }
    }
}
