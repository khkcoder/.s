package com.example.adapter;

// Adapter class - makes HeartModel compatible with BeatModel
public class HeartAdapter implements BeatModel {
    private HeartModel heartModel;
    private boolean running = false;

    public HeartAdapter(HeartModel heartModel) {
        this.heartModel = heartModel;
    }

    @Override
    public void start() {
        running = true;
        System.out.println("Heart beat monitoring started.");
    }

    @Override
    public void stop() {
        running = false;
        System.out.println("Heart beat monitoring stopped.");
    }

    @Override
    public int getBeatRate() {
        if (!running) {
            System.out.println("Heart monitor is not running!");
            return 0;
        }
        return heartModel.getHeartRate();
    }
}
