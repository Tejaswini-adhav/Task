package com.StringExample;

public class ReverseWord {

	public static void main(String[] args) {
		String str="Hello World";
		String []words=str.split(" ");
		
		for(int i=0;i<=words.length-1;i++)
		{
			String word=words[i];
			
			for(int j=word.length()-1;j>=0;j--)
			{
				System.out.print(word.charAt(j));
			}
			System.out.print(" ");
		}
	}
}
