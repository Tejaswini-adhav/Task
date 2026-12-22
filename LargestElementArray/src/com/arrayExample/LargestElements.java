package com.arrayExample;

public class LargestElements {

	public static void main(String[] args) {
		int[] arrayOfElements= {10,20,30,40,50};
		int largest=0;
		
		for(int i=0;i<arrayOfElements.length;i++)
		{
			if(arrayOfElements[i]>largest)
			{
				largest=arrayOfElements[i];
			}
		}
		System.out.println("Largest Value: "+largest);
	}
}
