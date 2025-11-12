package com.example.abstractfactory;

public class SamsungVideoRecorder implements VideoRecorder {
    @Override
    public void recordVideo() {
        System.out.println("Recording 8K video using Samsung Recorder.");
    }
}
