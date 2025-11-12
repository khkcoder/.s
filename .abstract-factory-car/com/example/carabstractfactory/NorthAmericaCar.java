package com.example.carabstractfactory;

public class NorthAmericaCar implements Car {
    @Override
    public void display() {
        System.out.println("North America Car: Built for long highways and strong engines.");
    }
}
