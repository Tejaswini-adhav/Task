package com.average;

import java.util.Scanner;

public class AverageArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];
        int sum = 0;
        double average;

        System.out.println("Enter 5 array elements:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        average = (double) sum / arr.length;

        System.out.println("Average of array elements: " + average);

        sc.close();
    }
}


