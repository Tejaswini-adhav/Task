package com.StringExample;
import java.util.Scanner;

public class DuplicateWords {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String str = sc.nextLine();

        // Convert sentence into lowercase
        str = str.toLowerCase();

        // Split sentence into words
        String[] words = str.split("\\s+");

        System.out.println("Duplicate words:");

        for (int i = 0; i < words.length; i++) {

            if (words[i].equals("")) {
                continue;
            }

            for (int j = i + 1; j < words.length; j++) {

                if (words[i].equals(words[j])) {

                    System.out.println(words[i]);

                    // Avoid printing the same duplicate again
                    for (int k = j; k < words.length; k++) {
                        if (words[i].equals(words[k])) {
                            words[k] = "";
                        }
                    }

                    break;
                }
            }
        }

        sc.close();
    }
}

