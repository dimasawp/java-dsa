package com.dimasawp.dsa.arrays;

public class Array1DExample {
    public static void main(String[] args) {
        int[] numbers = {1,2,3,4,5};

        System.out.println("Array elements: ");
        for (int num : numbers) {
            System.out.println(num);
        }

        System.out.println("First element: " + numbers[0]);
        numbers[0] = 10;
        System.out.println("Updated first element: " + numbers[0]);
        System.out.println("Array length: " + numbers.length);
    }
}
