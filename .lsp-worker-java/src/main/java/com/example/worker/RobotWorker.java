package com.example.worker;

/**
 * RobotWorker implements only Workable and Payable.
 * It does not need eat() or sleep() methods.
 */
public class RobotWorker implements Workable, Payable {

    @Override
    public void work() {
        System.out.println("Robot is assembling parts...");
    }

    @Override
    public void getPaid() {
        System.out.println("Robot maintenance budget allocated.");
    }
}
