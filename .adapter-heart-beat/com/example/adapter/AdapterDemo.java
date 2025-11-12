package com.example.adapter;

public class AdapterDemo {
    public static void main(String[] args) {
        HeartModel heart = new HeartModel(72); // 72 BPM initially

        // Using adapter
        BeatModel beatModel = new HeartAdapter(heart);

        beatModel.start();
        System.out.println("Current Beat Rate: " + beatModel.getBeatRate() + " BPM");

        heart.increaseRate();
        System.out.println("After increase, Beat Rate: " + beatModel.getBeatRate() + " BPM");

        heart.decreaseRate();
        System.out.println("After decrease, Beat Rate: " + beatModel.getBeatRate() + " BPM");

        beatModel.stop();
    }
}
