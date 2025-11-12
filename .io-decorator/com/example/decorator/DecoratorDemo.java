package com.example.decorator;

import java.io.*;

public class DecoratorDemo {
    public static void main(String[] args) {
        try {
            // Create a sample input file
            String inputText = "HELLO WORLD! JAVA DECORATOR PATTERN EXAMPLE.";
            File file = new File("sample.txt");
            FileWriter writer = new FileWriter(file);
            writer.write(inputText);
            writer.close();

            // Use LowerCaseInputStream to convert uppercase to lowercase
            InputStream in = new LowerCaseInputStream(new BufferedInputStream(new FileInputStream("sample.txt")));

            int c;
            System.out.println("Converted Text:");
            while ((c = in.read()) >= 0) {
                System.out.print((char) c);
            }

            in.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
