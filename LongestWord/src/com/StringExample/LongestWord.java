package com.StringExample;
import java.util.Scanner;

public class LongestWord {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String str = sc.nextLine();

        // Split sentence into words
        String[] words = str.split("\\s+");

        // Assume first word is the longest
        String longest = words[0];

        // Compare lengths of all words
        for (int i = 1; i < words.length; i++) {

            if (words[i].length() > longest.length()) {
                longest = words[i];
            }
        }

        System.out.println("Longest word: " + longest);
        System.out.println("Length: " + longest.length());

        sc.close();
    }
}

