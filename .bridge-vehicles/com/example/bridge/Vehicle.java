package com.example.bridge;

// Abstraction
public abstract class Vehicle {
    protected Workshop[] workshops;

    protected Vehicle(Workshop[] workshops) {
        this.workshops = workshops;
    }

    abstract public void manufacture();
}
