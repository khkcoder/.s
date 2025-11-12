package com.example.proxyimage;

// Proxy controls access to RealImage and implements lazy loading
public class ProxyImage implements Image {
    private String filename;
    private RealImage realImage;

    public ProxyImage(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
        if (realImage == null) {
            System.out.println("Proxy: Image not loaded yet. Loading now..."); 
            realImage = new RealImage(filename);
        } else {
            System.out.println("Proxy: Image already loaded. Using cached instance."); 
        }
        realImage.display();
    }
}
