package com.count;

public class Main {

	    public static void main(String[] args)
	    {
	        Employee e1 = new Employee(101, "Rahul");
	        Employee e2 = new Employee(102, "Amit");
	        Employee e3 = new Employee(103, "Sneha");
	        Employee e4 = new Employee(104, "Priya");

	        e1.display();
	        e2.display();
	        e3.display();
	        e4.display();

	        System.out.println("Total Objects Created: " + Employee.count);
	    
	}
}
