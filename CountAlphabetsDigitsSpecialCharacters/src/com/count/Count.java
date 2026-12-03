package com.count;

public class Count {

	public static void main(String[] args) {
		String str="Java12&3@";
		int digitCount=0;
		int symbolCount=0;
		int alphaCount=0;
		
		System.out.println("String: "+str);
		
		for(int i=0;i<=str.length()-1;i++)
		{
			char ch=str.charAt(i);
			if(ch>='A' && ch<='Z'  || ch>='a' && ch<='z')
			{
				alphaCount++;
			}
			else if(ch>='0' && ch<='9')
			{
				digitCount++;
			}
			else {
				symbolCount++;
			}
		}
		System.out.println("Digit count: "+digitCount);
		System.out.println("Alphabet count: "+alphaCount);
		System.out.println("Symbol count: "+symbolCount);
	}
}
