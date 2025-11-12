package com.example.bird;

public class LSPDemo {
    public static void main(String[] args) {
        Sparrow sparrow = new Sparrow("Jack");
        Penguin penguin = new Penguin("Penny");

        sparrow.display();
        sparrow.fly();

        penguin.display();
        penguin.swim();
    }
}
