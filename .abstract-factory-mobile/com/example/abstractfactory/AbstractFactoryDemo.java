package com.example.abstractfactory;

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        // Samsung Phone
        MobileFactory samsungFactory = new SamsungFactory();
        System.out.println("--- Samsung Phone ---");
        Camera samsungCam = samsungFactory.createCamera();
        VideoRecorder samsungVid = samsungFactory.createVideoRecorder();
        samsungCam.takePhoto();
        samsungVid.recordVideo();

        System.out.println();

        // Apple Phone
        MobileFactory appleFactory = new AppleFactory();
        System.out.println("--- Apple Phone ---");
        Camera appleCam = appleFactory.createCamera();
        VideoRecorder appleVid = appleFactory.createVideoRecorder();
        appleCam.takePhoto();
        appleVid.recordVideo();
    }
}
