package com.example.proxyimage;

public class ProxyDemo {
    public static void main(String[] args) {
        System.out.println("Creating proxies for images (no heavy loading yet)...\n");

        Image img1 = new ProxyImage("photo1_highres.jpg");
        Image img2 = new ProxyImage("photo2_highres.jpg");

        System.out.println("Requesting display of img1 first time:");
        img1.display(); // loads and displays

        System.out.println("\nRequesting display of img1 second time:");
        img1.display(); // uses cached

        System.out.println("\nRequesting display of img2:");
        img2.display(); // loads and displays

        System.out.println("\nRequesting display of img2 again:");
        img2.display(); // uses cached
    }
}
