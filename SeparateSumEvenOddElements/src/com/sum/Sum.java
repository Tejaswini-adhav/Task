package com.sum;

public class Sum {

	public static void main(String[] args) {
		int sumOdd=0;
		int sumEven=0;
		int [] arr= {10,11,12,13,14,15};
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2==0)
			{
				sumEven=arr[i]+sumEven;
			}
			else
			{
				sumOdd=arr[i]+sumOdd;
			}
		}
		System.out.println("Odd Sum: "+sumOdd);
		System.out.println("Even Sum: "+sumEven);
	}
}
