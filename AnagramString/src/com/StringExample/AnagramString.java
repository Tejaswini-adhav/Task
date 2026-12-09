package com.StringExample;
import java.util.Arrays;
import java.util.Scanner;

public class AnagramString {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first string:");
        String str1 = sc.nextLine();

        System.out.println("Enter second string:");
        String str2 = sc.nextLine();

        // Convert both strings into character arrays
        char[] ch1 = str1.toLowerCase().toCharArray();
        char[] ch2 = str2.toLowerCase().toCharArray();

        // Check length
        if (ch1.length != ch2.length) {
            System.out.println("Strings are not Anagrams");
        } 
        else {
            // Sort both character arrays
            Arrays.sort(ch1);
            Arrays.sort(ch2);

            // Compare both arrays
            if (Arrays.equals(ch1, ch2)) {
                System.out.println("Strings are Anagrams");
            } 
            else {
                System.out.println("Strings are not Anagrams");
            }
        }

        sc.close();
    }
}

