package com.example.composite;

public class CompositeDemo {
    public static void main(String[] args) {
        // Individual employees (leaves)
        Employee dev1 = new IndividualEmployee("Alice", "Developer", 70000);
        Employee dev2 = new IndividualEmployee("Bob", "Developer", 68000);
        Employee dev3 = new IndividualEmployee("Charlie", "Developer", 65000);
        Employee qa1 = new IndividualEmployee("Diana", "QA Engineer", 60000);

        // Managers (composites)
        Manager engManager = new Manager("Eve", "Engineering Manager", 90000);
        Manager headOfEng = new Manager("Frank", "Head of Engineering", 120000);

        // Build hierarchy
        engManager.add(dev1);
        engManager.add(dev2);
        engManager.add(qa1);

        headOfEng.add(engManager);
        headOfEng.add(dev3); // senior developer reporting directly

        // Print organization structure starting from Head of Engineering
        System.out.println("Organization Structure:");
        headOfEng.print("");

        // Compute total salary under head
        System.out.println();
        System.out.println("Total salary under " + headOfEng.getName() + ": " + headOfEng.totalSalary());

        // Demonstrate uniform treatment: operate on Employee reference
        System.out.println();
        printAllEmployees(headOfEng);
    }

    private static void printAllEmployees(Employee root) {
        System.out.println("Traversing using Employee interface:");
        root.print("");
    }
}
