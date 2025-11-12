package com.example.shapes;

public class ShapeDemo {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape square = new Square(4);
        Shape triangle = new Triangle(6, 3);

        System.out.println(circle);
        System.out.println(square);
        System.out.println(triangle);
    }
}
