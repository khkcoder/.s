package com.example.abstractfactory;

public class SamsungFactory implements MobileFactory {
    @Override
    public Camera createCamera() {
        return new SamsungCamera();
    }

    @Override
    public VideoRecorder createVideoRecorder() {
        return new SamsungVideoRecorder();
    }
}
