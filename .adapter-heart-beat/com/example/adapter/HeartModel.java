package com.example.adapter;

// Adaptee class (existing functionality)
public class HeartModel {
    private int heartRate;

    public HeartModel(int heartRate) {
        this.heartRate = heartRate;
    }

    public int getHeartRate() {
        return heartRate;
    }

    public void increaseRate() {
        heartRate += 5;
    }

    public void decreaseRate() {
        heartRate -= 5;
    }
}
