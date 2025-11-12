package com.example.abstractfactory;

public class AppleVideoRecorder implements VideoRecorder {
    @Override
    public void recordVideo() {
        System.out.println("Recording 4K video using Apple Recorder.");
    }
}
