package com.acessModifier;

public class Main {

	public static void main(String[] args) {
		Student student=new Student();
		
		student.setRollNo(101);
		System.out.println("Roll no: "+student.getRollNo());
		
		student.setName("Sakshi");
		System.out.println("Name: "+student.getName());
		
		student.setAddress("Pune");
		System.out.println("Address: "+student.getAddress());
		
		student.setFees(200000);
		System.out.println("Fees: "+student.getFees());
	}
}
