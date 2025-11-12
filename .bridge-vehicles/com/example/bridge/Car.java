package com.example.bridge;

public class Car extends Vehicle {
    public Car(Workshop[] workshops) {
        super(workshops);
    }

    @Override
    public void manufacture() {
        System.out.print("Car -> ");
        for (Workshop w : workshops) {
            w.work();
        }
    }
}
