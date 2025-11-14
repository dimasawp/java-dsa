package com.dimasawp.dsa.sorting;

public class insertionSort {
    // INSERTION SORT
    // Ambil nilai key, Geser semua elemen sebelah kiri key yang lebih besar (>) dari key satu langkah ke kanan, letakkan key di posisi yang benar.
    public static void insertionSort(int[] arr){
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int key = arr[i]; // Elemen yang akan disisipkan ke posisi benar
            int j = i - 1;

            // Geser elemen yang lebih besar dari key ke kanan
            while (j >= 0 && arr[j] > key){
                arr[j + 1] = arr[j];
                j--;
            }

            // Sisipkan key ke posisi yang tepat
            arr[j + 1] = key;
        }
    }

    public static void printArray(int[] arr){
        for (int val : arr){
            System.out.print(val + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {50, 20, 30, 40, 90, 80, 60, 70, 10};

        System.out.println("Sebelum sorting: ");
        printArray(arr);

        insertionSort(arr);

        System.out.println("Setelah sorting: ");
        printArray(arr);
    }
}
