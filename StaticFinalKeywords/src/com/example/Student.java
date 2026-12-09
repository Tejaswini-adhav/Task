package com.example;

public class Student {

    // Static variable
    static String college = "ABC College";

    // Static counter
    static int count = 0;

    // Final variable
    final int rollNo;

    // Static initialization block
    static
    {
        System.out.println("1. Static Block Executed");
        college = "XYZ College";
    }

    // Instance initialization block
    {
        System.out.println("3. Instance Block Executed");
    }

    // Constructor
    Student(int rollNo)
    {
        this.rollNo = rollNo;
        count++;

        System.out.println("4. Constructor Executed");
    }

    // Static method
    static void displayCount()
    {
        System.out.println("Total Objects: " + count);
    }

    // Final method
    final void display()
    {
        System.out.println("Roll No: " + rollNo);
        System.out.println("College: " + college);
    }
}



