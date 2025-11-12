package com.example.worker;

public class ISPDemo {
    public static void main(String[] args) {
        System.out.println("=== Human Worker ===");
        HumanWorker human = new HumanWorker();
        human.work();
        human.eat();
        human.sleep();
        human.getPaid();

        System.out.println("\n=== Robot Worker ===");
        RobotWorker robot = new RobotWorker();
        robot.work();
        robot.getPaid();
    }
}
