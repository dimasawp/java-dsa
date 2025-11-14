package com.dimasawp.dsa.sorting;

public class BubbleSort {
    public static void bubbleSort(int[] arr){
        int n = arr.length;
        boolean swapped;

        // Loop sebanyak array panjang array - 1 (proses pengurutan dilakukan dalam n -1 ronde)
        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            // Bandingkan element berdekatan
            for (int j = 0; j < n - i -1; j++) {
                if (arr[j] > arr[j+1]){
                    // Tukar posisi
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;

                    swapped = true;
                }
            }

            // Jika tidak ada pertukaran, array sudah berurutan
            if (!swapped) break;
        }
    }

    public static void printArray(int[] arr){
        for (int val : arr){
            System.out.print(val + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("Sebelum sorting: ");
        printArray(arr);

        bubbleSort(arr);

        System.out.println("Setelah sorting: ");
        printArray(arr);
    }
}
