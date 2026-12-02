package com.accessModifier;

public class Student {

	
	private int i=10;
	private String name="Abc";
	
	int j=20;
	String name1="PQR";
	
	public int k=30;
	public String name2="XYZ";
	
	
	public int getI() {
		return i;
	}
	public void setI(int i) {
		this.i = i;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getJ() {
		return j;
	}
	public void setJ(int j) {
		this.j = j;
	}
	public String getName1() {
		return name1;
	}
	public void setName1(String name1) {
		this.name1 = name1;
	}
	public int getK() {
		return k;
	}
	public void setK(int k) {
		this.k = k;
	}
	public String getName2() {
		return name2;
	}
	public void setName2(String name2) {
		this.name2 = name2;
	}
	
	void m1()
	{
		System.out.println("-------Private acess modifier-------");
		System.out.println("Value of i: "+i);
		System.out.println("Value of name: "+name);
	}
	
	
	
	
}
