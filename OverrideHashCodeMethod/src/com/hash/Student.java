package com.hash;
class Student
{
    int rollNo;
    String name;

    Student(int rollNo, String name)
    {
        this.rollNo = rollNo;
        this.name = name;
    }

    @Override
    public int hashCode()
    {
        return rollNo + name.hashCode();
    }
}



	
	

