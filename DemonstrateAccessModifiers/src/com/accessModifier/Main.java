package com.accessModifier;

public class Main {
	
	public static void main(String[] args) {
		Student s=new Student();
		s.m1();
		System.out.println("-------Public access modifier-------");
		System.out.println("Value of k: "+s.k);
		System.out.println("Value of name: "+s.name2);
		
		System.out.println("-------Default access modifier-------");
		System.out.println("Value of j: "+s.j);
		System.out.println("Value of name: "+s.name1);
		
	
	}

}
