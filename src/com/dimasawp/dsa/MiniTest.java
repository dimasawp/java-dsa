package com.dimasawp.dsa;

import java.util.Arrays;

public class MiniTest {
    // Fungsi Cek Bilangan Prima
    public static boolean isPrime(int number){
        if (number < 2) return false;
        for (int i = 2; i < number; i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    public static void printFoobar(){
        for (int i = 100; i > 1; i--) {
            if (isPrime(i)) continue; // Skip bilangan prima

            if (i % 15 == 0) {
                System.out.print("FooBarr");
            } else if (i % 3 == 0){
                System.out.print("Foo");
            } else if (i % 5 == 0){
                System.out.print("Bar");
            } else {
                System.out.print(i);
            }
            System.out.print(", ");
        }
    }

    // Fungsi Cek Palindrome
    public static String isPalindrome(String kata){
        char[] charArray = kata.toLowerCase().toCharArray();
        for (int i = 0; i < charArray.length / 2; i++) {
            char temp = charArray[i];
            charArray[i] = charArray[charArray.length - 1 - i];
            charArray[charArray.length - 1 - i] = temp;
        }

        // System.out.println(charArray);
        String kataReversed = new String(charArray);
        if (!kata.equals(kataReversed)) return "Bukan Palindrome";
        return "Palindrome";
    }

    // Fungsi Recursive
    public static void berhitung(int n, int start){
        System.out.print(start + ", ");
        if (start < n){
            berhitung(n, start + 1);
        }
    }

    public static void printBerhitung(int n){
        berhitung(n, 1);
    }

    public static void main(String[] args) {
        // 1. FooBar. (skip prime number, print foo if number is 0 when devide 3, print bar if number is 0 when devide 5, and print foobar if number is 0 when devide 3 and 5.)
        System.out.println("Nomor 1: ");
        printFoobar();
        System.out.println("\n");

        // 2. Palindrome
        String kata1 = "kasur rusak";
        String kata2 = "Ini Kuda";

        System.out.println("Nomor 2: ");
        System.out.println(isPalindrome(kata1));
        System.out.println(isPalindrome(kata2));
        System.out.println("\n");

        // 3. Print 1-10 without looping (while, do while, for)
        System.out.println("Nomor 3: ");
        System.out.print("Dengan 2 input: ");
        berhitung(10, 1); // Dengan 2 input
        System.out.print("\nDengan 1 input: ");
        printBerhitung(10); // Dengan 1 input
        System.out.println("\n");
    }
}
