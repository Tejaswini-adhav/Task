package com.example;

public class Main {

	    public static void main(String[] args)
	    {
	        Employee e1 = new Employee(101, "Rahul");
	        Employee e2 = new Employee(102, "Amit");

	        e1.display();
	        e2.display();

	        // Changing static variable
	        Employee.company = "Infosys";

	        // Changing instance variable
	        e1.name = "Sneha";

	        System.out.println("After Updating:");

	        e1.display();
	        e2.display();


	}

}
