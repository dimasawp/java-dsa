package com.dimasawp.dsa.sorting;

public class SelectionSort {

    // SELECTION SORT
    // Cari nilai terkecil dahulu dan taruh paling kiri, dan seterusnya
    public static void selectionSort(int[] arr){
        int n = arr.length;

        // Loop dari indeks pertama sampai n - 1
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            // Cari elemen terkecil di sisa array
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }

            // Tukar elemen terkecil dengan elemen posisi i
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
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

        selectionSort(arr);

        System.out.println("Setelah sorting: ");
        printArray(arr);
    }
}
