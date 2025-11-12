package com.example.abstractfactory;

public class SamsungCamera implements Camera {
    @Override
    public void takePhoto() {
        System.out.println("Taking photo with Samsung 200MP Camera.");
    }
}
