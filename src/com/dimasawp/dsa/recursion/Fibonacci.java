package com.dimasawp.dsa.recursion;

public class Fibonacci {
    // Fungsi recursive hitung deret fibonacci
    // Fibonacci adalah  perhitungan yang setiap elemen = jumlah dua elemen sebelumnya:
    // Contoh: 0, 1, 1, 2, 3, 5, 8, 13, ...
    public static int fibonacci(int n){
        if (n <= 1){
            return n;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println("Fibonacci sequence of " + n + ": ");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }
}
