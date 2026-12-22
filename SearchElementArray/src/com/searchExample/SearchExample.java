package com.searchExample;

import java.util.Scanner;

public class SearchExample {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter element need to search: ");
		int search=sc.nextInt();
		boolean found=false;
		
		int [] arr= {10,11,13,45,76};
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==search)
			{
				System.out.println("Element found at index "+i);
				found=true;
				break;
			}
		}
		if(found==false)
		{
			System.out.println("Element is not found");
		}
	}
}
