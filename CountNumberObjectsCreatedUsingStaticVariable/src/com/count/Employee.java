package com.count;

public class Employee {
    int id;
    String name;

    static int count = 0;

    Employee(int id, String name)
    {
        this.id = id;
        this.name = name;

        count++;  // Increment static counter
    }

    void display()
    {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
    }
}
