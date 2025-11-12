package com.example.bird;

public class Sparrow extends FlyingBird {

    public Sparrow(String name) {
        super(name);
    }

    @Override
    public void fly() {
        System.out.println(name + " is flying high in the sky!");
    }

    @Override
    public void display() {
        System.out.println("I am a Sparrow named " + name);
    }
}
