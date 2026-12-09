package com.example;

public class Employee {

    int id;                     // Instance variable
    String name;                // Instance variable

    static String company = "TCS";  // Static variable

    Employee(int id, String name)
    {
        this.id = id;
        this.name = name;
    }

    void display()
    {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Company: " + company);
        System.out.println("------------------");
    }
}

