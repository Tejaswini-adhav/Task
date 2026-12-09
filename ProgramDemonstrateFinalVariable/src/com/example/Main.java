package com.example;

public class Main {
	    public static void main(String[] args)
	    {
	        Student s1 = new Student();

	        s1.display();

	        // Trying to change final variable
	        // s1.rollNo = 102;  // Compile-time error
	    }

}
