package com.dimasawp.dsa.recursion;

public class Factorial {
    // Fungsi rekursive hitung faktorial
    // Contoh: 5! = 5 × 4 × 3 × 2 × 1 = 120
    public static int factorial(int n){
        if (n == 0 || n == 1){
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println("Factorial of " + n + "!: " + factorial(n));
    }
}
