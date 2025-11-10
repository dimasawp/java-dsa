package com.dimasawp.dsa.advanced;

import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {
        // Buat HashSet berupa String
        // HashSet dibangun diatas HashMap namun hanya menyimpan elemen uniknya (jadi hanya value saja, tapi valuenya itupun unik)
        // Beda dengan HashMap, HashSet tidak bisa update karena tidak ada key. sehingga untuk melakukan update harus remove() -> add()
        HashSet<String> names = new HashSet<>();

        names.add("Dimas");
        names.add("Akmal");
        names.add("Widi");
        names.add("Pradana");

        // Cetal Isi HashSet
        System.out.println("Isi HashSet: " + names);

        // Cek
        System.out.println("Apakah ada 'Akmal'? " + names.contains("Akmal"));
        System.out.println("Apakah ada 'Budi? " + names.contains("Budi"));

        // Hapus Elemen
        names.remove("Dimas");
        System.out.println("Isi HashSet setelah hapus data 'Dimas': " + names);

        // Iterasi
        System.out.println("Iterasi elemen: ");
        for (String name : names){
            System.out.println(" - " + name);
        }
    }
}
