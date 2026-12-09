package com.order;

public class Student {

    // Static Block
    static
    {
        System.out.println("Static Block Executed");
    }

    // Instance Block
    {
        System.out.println("Instance Block Executed");
    }

    // Constructor
    Student()
    {
        System.out.println("Constructor Executed");
    }
}

