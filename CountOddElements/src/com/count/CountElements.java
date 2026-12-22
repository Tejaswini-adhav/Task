package com.count;

public class CountElements {

	public static void main(String[] args) {
			int[] arrayOfInt= {1,4,6,3,7,10};
			int count=0;
			for(int i=0;i<arrayOfInt.length;i++)
			{
				if(arrayOfInt[i]%2==1)
				{
					count++;
				}
			}
			System.out.println("Even Number Count: "+count);
			
		
	}
}
