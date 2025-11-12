Proxy Pattern - Image Loading Example (Java)
===========================================

Description:
- This example shows the Proxy Pattern where the ProxyImage controls access to a RealImage.
- The RealImage simulates an expensive load operation (e.g., reading a large image from disk).
- ProxyImage performs lazy loading: the image is only loaded when display() is first called.
- Subsequent calls use the cached RealImage instance, avoiding repeated heavy loads.

Files:
- Image.java        -> Subject interface
- RealImage.java    -> Real subject that simulates heavy loading
- ProxyImage.java   -> Proxy that lazily loads and caches the RealImage
- ProxyDemo.java    -> Demo main class

How to compile & run:
1. Compile: javac com/example/proxyimage/*.java
2. Run:     java com.example.proxyimage.ProxyDemo

Expected Output (example):
Creating proxies for images (no heavy loading yet)...

Requesting display of img1 first time:
Proxy: Image not loaded yet. Loading now...
Loading image from disk: photo1_highres.jpg
Displaying image: photo1_highres.jpg

Requesting display of img1 second time:
Proxy: Image already loaded. Using cached instance.
Displaying image: photo1_highres.jpg

Requesting display of img2:
Proxy: Image not loaded yet. Loading now...
Loading image from disk: photo2_highres.jpg
Displaying image: photo2_highres.jpg

Requesting display of img2 again:
Proxy: Image already loaded. Using cached instance.
Displaying image: photo2_highres.jpg
