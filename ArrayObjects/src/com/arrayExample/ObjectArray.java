package com.arrayExample;

public class ObjectArray {

	int id;
	String name;
	double marks;
	
	public ObjectArray(int id,String name,double marks) {
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
	
	void display()
	{
		System.out.println("Id: "+id+"  "+"Name: "+name+"  "+"Marks: "+marks);
	}
	
	public static void main(String[] args) {
		ObjectArray [] arr=new ObjectArray[3];
		
		arr[0]=new ObjectArray(100, "James", 90);
		arr[1]=new ObjectArray(101, "Peter", 87);
		arr[2]=new ObjectArray(102, "Oliver", 89);
		
		
		for(int i=0;i<=arr.length-1;i++)
		{
			arr[i].display();
			
		}
	}
}
