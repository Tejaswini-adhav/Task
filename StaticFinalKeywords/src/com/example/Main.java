package com.example;


public class Main {

	    // Static block of Main class
	    static
	    {
	        System.out.println("Main Class Static Block");
	    }

	    public static void main(String[] args)
	    {
	        System.out.println("2. Main Method Started");

	        // Creating first object
	        Student s1 = new Student(101);

	        s1.display();

	        System.out.println("------------------");

	        // Creating second object
	        Student s2 = new Student(102);

	        s2.display();

	        System.out.println("------------------");

	        // Calling static method without object
	        Student.displayCount();

	        // Creating object of final class
	        Demo d = new Demo();
	        d.show();

	        // Final variable cannot be changed
	        // s1.rollNo = 105; // Compile-time error
	    }
}
