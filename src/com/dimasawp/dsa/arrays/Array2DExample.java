package com.dimasawp.dsa.arrays;

public class Array2DExample {
    public static void main(String[] args) {
        int [][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Array elements: ");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.println(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Get element at row 2, col 3: " + matrix[1][2]);
        System.out.println("First element: " + matrix[0][0]);
        matrix[0][0] = 10;
        System.out.println("Updated first element: " + matrix[0][0]);
    }
}
