package com.variableExample;

class Student
{
    int rollNo;
    String name;
    
    static String collegeName = "ABC College";
    
    Student(int rollNo, String name)
    {
        this.rollNo = rollNo;
        this.name = name;
    }
    
    void display()
    {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("College Name: " + collegeName);
        System.out.println("-------------------");
    }
}


