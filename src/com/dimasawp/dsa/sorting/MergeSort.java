package com.dimasawp.dsa.sorting;

public class MergeSort {
    // MERGE SORT
    // Divide (Pecahkan menjadi  2 bagian hingga ukuran 1 elemen) -> Conquer (Urutkan masing" bagian secara rekursif) -> Merge (Gabungkan 2 array terurut menjadi 1 array terurut besar).
    public static void mergeSort (int[] arr, int left, int right){
        if (left < right){
            int mid = (left + right) / 2;

            // Bagi 2 bagian (Divide)
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            // Gabungkan hasilnya (Merge)
            merge(arr, left, mid, right);
        }
    }

    public static void merge(int[] arr, int left, int mid, int right){
        // Panjang array kiri & kanan
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Buat array smeentara
        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];

        // Copy data ke array sementara
        for (int i = 0; i < n1; i++) leftArr[i] = arr[left + i];
        for (int i = 0; i < n2; i++) rightArr[i] = arr[mid + 1 + i];

        int i = 0, j = 0, k = left;

        // Gabungkan kedua array
        while (i < n1 && j < n2){
            if (leftArr[i] <= rightArr[j]){
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }

        // Copy sisa elemen kiri (jika ada)
        while (i < n1) arr[k++] = leftArr[i++];

        // Copy sisa elemen kanan (jika ada)
        while (j < n2) arr[k++] = rightArr[j++];
    }

    public static void printArray(int[] arr){
        for (int val : arr) System.out.print(val + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {50, 20, 30, 40, 90, 80, 60, 70, 10};

        System.out.println("Sebelum sorting: ");
        printArray(arr);

        mergeSort(arr, 0, arr.length - 1);

        System.out.println("Setelah sorting: ");
        printArray(arr);
    }
}
