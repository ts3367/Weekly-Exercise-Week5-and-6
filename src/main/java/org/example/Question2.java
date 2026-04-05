package org.example;

import java.util.Scanner;
public class Question2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        // Input 5 numbers
        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        // Check each number
        for (int i = 0; i < 5; i++) {
            int num = arr[i];

            if (num > 0) {
                System.out.println(num + " is Positive");

                if (num % 2 == 0) {
                    System.out.println(num + " is Even");
                } else {
                    System.out.println(num + " is Odd");
                }

            } else if (num < 0) {
                System.out.println(num + " is Negative");
            } else {
                System.out.println(num + " is Zero");
            }
        }

        // Compare first and last elements
        int first = arr[0];
        int last = arr[4];

        if (first == last) {
            System.out.println("First and last elements are Equal");
        } else if (first > last) {
            System.out.println("First element is Greater than last element");
        } else {
            System.out.println("First element is Less than last element");
        }

        sc.close();
    }
}