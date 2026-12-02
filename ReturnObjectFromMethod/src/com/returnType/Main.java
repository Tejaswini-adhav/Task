package com.returnType;

public class Main {

	public Student addStudent()
	{
		Student s=new Student();
		s.id=12;
		s.name="Abc";
		s.marks=90;
		return s;
	}
	
	public static void main(String[] args) {
		Main main=new Main();
		Student std=main.addStudent();
		System.out.println("Student details: "+std.id+" "+std.name+" "+std.marks);
	}
}
