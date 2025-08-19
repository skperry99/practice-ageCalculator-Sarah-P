package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age;

        System.out.print("What is your current age: ");
        age = scanner.nextInt();
        scanner.nextLine();

        int yearsLeft = 100 - age;

        System.out.printf("You have %d years until you are 100", yearsLeft);

        scanner.close();

    }
}