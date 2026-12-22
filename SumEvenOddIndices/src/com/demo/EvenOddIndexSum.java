package com.demo;

import java.util.Scanner;

public class EvenOddIndexSum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        int evenSum = 0;
        int oddSum = 0;

        System.out.println("Enter 5 array elements:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {

            if (i % 2 == 0) {
                evenSum = evenSum + arr[i];
            } else {
                oddSum = oddSum + arr[i];
            }
        }

        System.out.println("Sum of even index elements: " + evenSum);
        System.out.println("Sum of odd index elements: " + oddSum);

        sc.close();
    }
}
