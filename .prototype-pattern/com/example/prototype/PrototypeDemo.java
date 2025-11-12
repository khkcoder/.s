package com.example.prototype;

public class PrototypeDemo {
    public static void main(String[] args) {
        Circle circle1 = new Circle(10);
        Rectangle rectangle1 = new Rectangle(5, 8);

        circle1.draw();
        rectangle1.draw();

        System.out.println();

        Shape circle2 = circle1.clone();
        Shape rectangle2 = rectangle1.clone();

        circle2.draw();
        rectangle2.draw();

        System.out.println("\nAre original and cloned Circle the same object? " + (circle1 == circle2));
        System.out.println("Are original and cloned Rectangle the same object? " + (rectangle1 == rectangle2));
    }
}
