package com.difference;

import java.util.Scanner;

public class ArrayDifference {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        System.out.println("Enter 5 array elements:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        int difference = max - min;

        System.out.println("Largest element: " + max);
        System.out.println("Smallest element: " + min);
        System.out.println("Difference: " + difference);

        sc.close();
    }
}

