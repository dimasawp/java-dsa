package com.dimasawp.dsa.basics;

public class StringExamples {
    public static void main(String[] args) {
        String name = "Dimas";
        System.out.println("Length: " + name.length());
        System.out.println("First Character: " + name.charAt(0));
        System.out.println("Substring: " + name.substring(1,4));

        String a = "hello";
        String b = "hello";
        String c = new String("hello");
        System.out.println(a == b);
        System.out.println(a.equals(c));

        StringBuilder sb = new StringBuilder("Java");
        sb.append(" DSA");
        sb.reverse();
        System.out.println("Reversed: " + sb);
    }
}
