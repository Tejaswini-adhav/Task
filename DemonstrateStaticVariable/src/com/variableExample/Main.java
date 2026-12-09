package com.variableExample;

public class Main {
  public static void main(String[] args)
	    {
	        Student s1 = new Student(101, "Rahul");
	        Student s2 = new Student(102, "Amit");
	        Student s3 = new Student(103, "Sneha");
	        
	        s1.display();
	        s2.display();
	        s3.display();
	        
	        // Updating static variable using class name
	        Student.collegeName = "XYZ College";
	        
	        System.out.println("After updating college name:");
	        
	        s1.display();
	        s2.display();
	        s3.display();
	    
	}
}
