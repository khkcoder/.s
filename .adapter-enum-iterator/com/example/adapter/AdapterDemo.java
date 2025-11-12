package com.example.adapter;

import java.util.*;

public class AdapterDemo {
    public static void main(String[] args) {
        Vector<String> vector = new Vector<>();
        vector.add("Apple");
        vector.add("Banana");
        vector.add("Cherry");

        Enumeration<String> enumeration = vector.elements();

        // Use Adapter to convert Enumeration to Iterator
        Iterator<String> iterator = new EnumerationIteratorAdapter<>(enumeration);

        System.out.println("Iterating using Iterator (via Adapter):");
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
