package com.example.proxyimage;

// Real subject that does the heavy lifting (loading an image)
public class RealImage implements Image {
    private String filename;

    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }

    private void loadFromDisk() {
        // Simulate expensive loading operation
        System.out.println("Loading image from disk: " + filename);
        try {
            Thread.sleep(600); // simulate delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void display() {
        System.out.println("Displaying image: " + filename);
    }
}
