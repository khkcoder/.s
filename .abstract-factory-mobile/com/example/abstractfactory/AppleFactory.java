package com.example.abstractfactory;

public class AppleFactory implements MobileFactory {
    @Override
    public Camera createCamera() {
        return new AppleCamera();
    }

    @Override
    public VideoRecorder createVideoRecorder() {
        return new AppleVideoRecorder();
    }
}
