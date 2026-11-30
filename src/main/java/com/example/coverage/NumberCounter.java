package com.example.coverage;

/** Counts how many of two integers are positive. */
public class NumberCounter {
    public static int countPositiveNumbers(int first, int second) {
        int[] numbers = {first, second};
        int count = 0;

        for (int number : numbers) {
            if (number > 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int result = countPositiveNumbers(5, -3);
        System.out.println("Number of positive values: " + result);
    }
}
