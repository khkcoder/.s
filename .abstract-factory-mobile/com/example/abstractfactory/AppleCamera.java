package com.example.abstractfactory;

public class AppleCamera implements Camera {
    @Override
    public void takePhoto() {
        System.out.println("Taking photo with Apple Pro Camera.");
    }
}
