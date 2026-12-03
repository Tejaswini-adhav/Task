package com.count;

public class CountingCase {

	
	public static void main(String[] args) {
		String str="HelloWorld";
		int countUpper=0;
		int countLower=0;
		System.out.println("String: "+str);
		
		for(int i=0;i<=str.length()-1;i++)
		{
			char ch=str.charAt(i);
			if(ch>='A' && ch<='Z')
			{
				countUpper++;
			}
			else
			{
				countLower++;
			}
		}
		System.out.println("String contain Upper case: "+countUpper);
		System.out.println("String contain Upper case: "+countLower);
	}
}
