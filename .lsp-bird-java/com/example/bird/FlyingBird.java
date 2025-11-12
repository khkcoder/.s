package com.example.bird;

public abstract class FlyingBird extends Bird {
    public FlyingBird(String name) {
        super(name);
    }

    public abstract void fly();
}
