package com.demo;

public class Main {

	    public static void main(String[] args)
	    {
	        Student s1 = new Student(101, "Rahul");
	        Student s2 = new Student(102, "Amit");
	        Student s3 = new Student(103, "Sneha");
	        Student s4 = new Student(104, "Priya");

	        s1.display();
	        s2.display();
	        s3.display();
	        s4.display();

	        System.out.println("Total Objects Created: " + Student.count);
	    }
}
