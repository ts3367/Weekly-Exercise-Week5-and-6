package org.example;

import java.util.Scanner;

public class Question1 {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter age of student " + i + ": ");
            int age = scanner.nextInt();

            if (age >= 18) {
                System.out.println("Student " + i + " can vote.");
            }
        }

        scanner.close();
    }
}