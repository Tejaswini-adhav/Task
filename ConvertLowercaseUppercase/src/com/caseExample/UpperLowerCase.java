package com.caseExample;

public class UpperLowerCase {
	
	public static void main(String[] args) {
		String str="abc";
		str=str.toLowerCase();
		for(int i=0;i<=str.length()-1;i++)
		{
			char ch=str.charAt(i);
			if(ch>='a' && ch<='z')
			{	
				ch=(char)(ch-32);
				System.out.print(ch);
			}
		}
	}

}
