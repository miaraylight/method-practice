package com.pluralsight;

public class CompareNumbers {
    public static void main(String[] args) {
        isEven(6);
        isEven(3);
        isPositive(43.7);
        isPositive(-377);
    }

    private static void isEven (int number) {
        if (number % 2 == 0) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }
    }

    private static void isPositive (double number) {
        if (number > 0) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }
    }
}
