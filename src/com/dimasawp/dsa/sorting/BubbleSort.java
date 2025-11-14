package com.dimasawp.dsa.sorting;

public class BubbleSort {

    // BUBBLE SORT
    // Gelembung paling besar diletakkan di posisi paling kanan, lalu cari gelembung paling besar kedua untuk diletakkan di posisi kedua dari kanan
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
        int[] arr = {50, 20, 30, 40, 90, 80, 60, 70, 10};

        System.out.println("Sebelum sorting: ");
        printArray(arr);

        bubbleSort(arr);

        System.out.println("Setelah sorting: ");
        printArray(arr);
    }
}
