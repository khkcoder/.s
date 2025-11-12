package com.example.bird;

public class Penguin extends Bird {

    public Penguin(String name) {
        super(name);
    }

    @Override
    public void display() {
        System.out.println("I am a Penguin named " + name + ", and I cannot fly!");
    }

    public void swim() {
        System.out.println(name + " is swimming in the cold ocean!");
    }
}
