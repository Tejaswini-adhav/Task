package com.whiteSpace;

public class WhiteSpaces {
	
	public static void main(String[] args) {
		String str="     Java Programming    ";
		System.out.println("Before Trim:"+str);
		str=str.replace(" ", "");
		System.out.println("After Trim:"+str);
	}

}
