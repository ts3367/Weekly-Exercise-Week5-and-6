package org.example;

import java.util.Scanner;

public class Question5 {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Take input
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Step 2: Create array with max size 10
        int maxDigit = 10;
        int[] digits = new int[maxDigit];

        // Step 3: Index variable
        int index = 0;

        // Step 4: Extract digits and store in array
        while (number != 0) {
            digits[index] = number % 10;
            number = number / 10;
            index++;

            if (index == maxDigit) {
                break;
            }
        }

        // Step 5: Initialize largest and second largest
        int largest = 0;
        int secondLargest = 0;

        // Step 6: Find largest and second largest
        for (int i = 0; i < index; i++) {

            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        // Step 7: Display results
        System.out.print("Digits stored: ");
        for (int i = 0; i < index; i++) {
            System.out.print(digits[i] + " ");
        }

        System.out.println("\nLargest digit: " + largest);

        if (secondLargest == 0 && largest != 0) {
            System.out.println("No distinct second largest digit.");
        } else {
            System.out.println("Second largest digit: " + secondLargest);
        }

        sc.close();
    }
}