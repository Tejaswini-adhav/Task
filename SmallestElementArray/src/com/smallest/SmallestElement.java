package com.smallest;

public class SmallestElement {

	public static void main(String[] args) {
		int[] arrayOfElements= {10,20,30,40,50};
		int smallest=arrayOfElements[0];
		
		for(int i=0;i<arrayOfElements.length;i++)
		{
			if(arrayOfElements[i]>smallest)
			{
				smallest=arrayOfElements[i];
			}
		}
		System.out.println("Smallest Value: "+smallest);
	}
}
