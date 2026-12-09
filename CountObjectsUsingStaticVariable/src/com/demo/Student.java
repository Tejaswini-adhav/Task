package com.demo;

public class Student {

    int rollNo;
    String name;

    static int count = 0;

    Student(int rollNo, String name)
    {
        this.rollNo = rollNo;
        this.name = name;

        count++;  // Increment count whenever object is created
    }

    void display()
    {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
    }
}


