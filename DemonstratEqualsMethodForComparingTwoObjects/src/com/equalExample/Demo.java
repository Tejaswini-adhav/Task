package com.equalExample;

public class Demo {
	int id;
	String name;
	
	public Demo(int id,String name) {
		this.id=id;
		this.name=name;
	}
	
	public static void main(String[] args) {
		Demo d=new Demo(12,"John");
		Demo d1=new Demo(12,"John");
		System.out.println(d==d1);
		System.out.println(d.equals(d1));
	}

}
