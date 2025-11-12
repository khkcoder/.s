package com.example.worker;

/**
 * HumanWorker implements all interfaces:
 * Workable, Feedable, Restable, and Payable
 */
public class HumanWorker implements Workable, Feedable, Restable, Payable {

    @Override
    public void work() {
        System.out.println("Human is working...");
    }

    @Override
    public void eat() {
        System.out.println("Human is eating lunch...");
    }

    @Override
    public void sleep() {
        System.out.println("Human is sleeping...");
    }

    @Override
    public void getPaid() {
        System.out.println("Human received salary.");
    }
}
