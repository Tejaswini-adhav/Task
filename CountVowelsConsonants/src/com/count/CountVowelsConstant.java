package com.count;

public class CountVowelsConstant {

	public static void main(String[] args) {
		String str="JavaProgram";
		int count_vowels=0;
		int count_const=0;
		
		str = str.toLowerCase();
		System.out.println("String: "+str);
		
		for(int i=0;i<=str.length()-1;i++) {
			
			
			char ch=str.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u' && ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
			{
				count_vowels++;
			}
			
			else {
				count_const++;
			}
		}
		System.out.println("Counting vowels: "+count_vowels);
		System.out.println("Counting constants: "+count_const);
	}
	
}
