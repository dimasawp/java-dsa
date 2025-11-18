package com.dimasawp.dsa.searching;

import java.lang.reflect.Array;
import java.util.Arrays;

public class BinarySearch {
    // BINARY SEARCH
    // Array wajib sudah berurutan, membagi array menjadi 2 dan bila target lebih kecil dari nilai mid maka cari target di array bagian kiri, dan bila nilai target lebih besar dari nilai mid maka cari di array bagian kanan.
    public static int binarySearchIterative(int[] arr, int target){
        int left = 0;
        int right = arr.length - 1;

        while (left <= right){
            int mid = (left + right) / 2;

            if (arr[mid] == target) return mid; // Hasil

            if (arr[mid] < target){
                left = mid + 1; // Geser left nya dari 0 ke mid + 1 dan cari di kanan
            } else {
                right = mid - 1; // Geser right nya dari arr.length - 1 ke mid - 1 lalu cari di kiri
            }
        }

        return -1;
    }

    public static int binarySearchRecursive(int[] arr, int left, int right, int target){
        if (left > right) return -1; // Tidak ada ruang pencarian karena left > right

        int mid = (left + right) / 2;

        if (arr[mid] == target) return mid; // Hasil

        if (arr[mid] < target){
            return binarySearchRecursive(arr, mid + 1, right, target); // Lakukan pencarian dengan recursive di sebelah kanan
        } else {
            return binarySearchRecursive(arr, left, mid - 1, target); // Lakukan pencarian dengan recursive di sebelah kiri
        }
    }

    public static void main(String[] args) {
        int[] arr = {50, 20, 30, 40, 90, 80, 60, 70, 10};
        Arrays.sort(arr); // Binary search mewajibkan arraynya harus sudah berurutan jadi [10, 20, 30, 40, 50, 60, 70, 80, 90]
        int target = 70;
        System.out.println("Dari array ini: " + Arrays.toString(arr) + ", cari nilai " + target);

        System.out.println("Binary search iterative");
        System.out.println("Index: " + binarySearchIterative(arr, target));

        System.out.println("Binary search Recursive");
        System.out.println("Index: " + binarySearchRecursive(arr, 0, arr.length - 1, target));
    }
}
