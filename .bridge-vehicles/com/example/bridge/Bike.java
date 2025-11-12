package com.example.bridge;

public class Bike extends Vehicle {
    public Bike(Workshop[] workshops) {
        super(workshops);
    }

    @Override
    public void manufacture() {
        System.out.print("Bike -> ");
        for (Workshop w : workshops) {
            w.work();
        }
    }
}
