package com.duplicate;

public class DuplicateValues {
	
	public static void main(String[] args) {
		
	String s="programming";
	String result = "";

    for (int i = 0; i < s.length(); i++) {

        char ch = s.charAt(i);

        if (result.indexOf(ch) == -1) {
            result = result + ch;
        }
    }

    System.out.println("Original String: " + s);
    System.out.println("After Removing Duplicates: " + result);
}
}



