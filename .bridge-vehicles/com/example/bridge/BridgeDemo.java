package com.example.bridge;

public class BridgeDemo {
    public static void main(String[] args) {
        Workshop produce = new ProduceWorkshop("Factory A");
        Workshop assemble = new AssembleWorkshop("Assembly Line 1");

        Vehicle car = new Car(new Workshop[]{produce, assemble});
        Vehicle bike = new Bike(new Workshop[]{produce, assemble});

        car.manufacture();
        bike.manufacture();

        // Different combination: another produce/assemble location
        Workshop produce2 = new ProduceWorkshop("Factory B");
        Workshop assemble2 = new AssembleWorkshop("Assembly Line 2");

        Vehicle car2 = new Car(new Workshop[]{produce2, assemble2});
        car2.manufacture();
    }
}
