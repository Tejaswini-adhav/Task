package com.count;

public class CountElements {

	public static void main(String[] args) {
		int countPositive=0;
		int countNegative=0;
		int countZero=0;
		int [] arr= {67,-86,46,0,-76,-90};
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==0)
			{
				countZero++;
			}
			else if(arr[i]<0)
			{
				countNegative++;
			}
			else
			{
				countPositive++;
			}
		}
		System.out.println("Negative Elements Count: "+countNegative);
		System.out.println("Positive Elements Count: "+countPositive);
		System.out.println("Zero Elements Count: "+countZero);
	}
}
