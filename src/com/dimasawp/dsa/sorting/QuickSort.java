package com.dimasawp.dsa.sorting;

public class QuickSort {
    // QUICK SORT
    // 1. pilih pivot (elemen terakhir),
    // 2. partition: Elemen < dari pivot -> pindah ke kiri, Elemen > dari pivot -> pindah ke kanan
    // 3. Pivot dipasang pada posisi yang benar
    // 4. Quick sort dipanggil rekursif ke kiri dan kanan pivot
    public static void quickSort(int[] arr, int low, int high){
        if (low < high){
            // Tentukan pivot dan tempatkan diposisi yang benar
            int pivotIndex = partition(arr, low, high);

            // Rekursif ke kiri dan kanan pivot
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    public static int partition(int[] arr, int low, int high){
        int pivot  =  arr[high]; // Pivot  = elemen terakhir
        int i = low - 1; // Batas elemen lebih kecil dari pivot

        for (int j = low; j < high; j++){
            // Jika elemen lebih kecil dari pivot -> tukar ke kiri
            if (arr[j] < pivot){
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Tempatkan pivot di posisi yang benar
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1; // Posisi pivot
    }

    public static void printArray(int[] arr){
        for (int val : arr) System.out.print(val + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {50, 20, 30, 40, 90, 80, 60, 70, 10};

        System.out.println("Sebelum sorting: ");
        printArray(arr);

        quickSort(arr, 0, arr.length - 1);

        System.out.println("Setelah sorting: ");
        printArray(arr);
    }
}
