package com.dimasawp.dsa.basics;

public class LoopsAndFunctions {
    // contoh method sederhana
    public static int sum(int a, int b){
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println("Hello Loops & Functions!");

        // loop contoh
        for (int i = 1; i <= 5; i++) {
            System.out.println("Count: " + i);
        }

        // panggil method sum
        int result = sum(3,7);
        System.out.println("Sum: " + result);
    }
}
