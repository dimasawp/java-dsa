package com.dimasawp.dsa.searching;

public class LinearSearch {
    // LINEAR SEARCH
    // Tidak perlu array terurut, langsung cek 1 per 1 nilai dalam array. Sangat mudah namun akan lambat bila data terlalu besar.
    public static int linearSearch(int[] arr, int target){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target){
                return i;
            }
        }
        return -1; // Tidak ditemukan
    }

    public static void main(String[] args) {
        int[] arr = {50, 20, 30, 40, 90, 80, 60, 70, 10};
        int target = 70;

        int result = linearSearch(arr, target);

        if (result != -1){
            System.out.println("Hasil pencarian nilai 70 dari array berada di index: " + result);
        } else {
            System.out.println("Nilai 70 tidak ditemukan!");
        }

    }
}
