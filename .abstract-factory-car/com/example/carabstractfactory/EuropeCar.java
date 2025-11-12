package com.example.carabstractfactory;

public class EuropeCar implements Car {
    @Override
    public void display() {
        System.out.println("Europe Car: Built for compact roads and fuel efficiency.");
    }
}
