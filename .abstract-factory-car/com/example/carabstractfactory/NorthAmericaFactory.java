package com.example.carabstractfactory;

public class NorthAmericaFactory implements CarFactory {
    @Override
    public Car createCar() {
        return new NorthAmericaCar();
    }

    @Override
    public Specification createSpecification() {
        return new NorthAmericaSpec();
    }
}
