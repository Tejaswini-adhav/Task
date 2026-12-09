package com.StringExample;
import java.util.Scanner;

public class StringRotation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first string:");
        String str1 = sc.nextLine();

        System.out.println("Enter second string:");
        String str2 = sc.nextLine();

        // Check whether lengths are equal
        if (str1.length() == str2.length()) {

            // Concatenate first string with itself
            String str3 = str1 + str1;

            // Check whether second string is present
            if (str3.contains(str2)) {
                System.out.println("Strings are rotations of each other");
            } 
            else {
                System.out.println("Strings are not rotations");
            }

        } 
        else {
            System.out.println("Strings are not rotations");
        }

        sc.close();
    }
}
