package com.dimasawp.dsa.advanced;

import java.util.HashMap;

public class HashMapExample {
    public static void main(String[] args) {
        // Buat HashMap misal (key:String, value:Integer)
        // HashMap adalah struktur data yang menyimpan key dengan valuenya (seperti object di JS)
        HashMap<String, Integer> map = new HashMap<>();

        map.put("Dimas", 90);
        map.put("Akmal", 85);
        map.put("Widi", 78);

        // Cetak Semua Data
        System.out.println("Semua Data Awal: " + map);

        // Ambil Data Dengan Key
        System.out.println("Nilai Dimas: " + map.get("Dimas"));

        // Update Data
        System.out.println("Nilai Akmal Sebelum Update: " + map.get("Akmal"));
        map.put("Akmal", 88);
        System.out.println("Nilai Akmal Setelah Update: " + map.get("Akmal"));

        // Hapus Data
        map.remove("Widi");
        System.out.println("Setelah Hapus Widi: " + map);

        System.out.println("Iterasi Data: ");
        for (String key : map.keySet()){ // Lakukan loop melalui semua key dan ambil semua value yang sesuai dengan key tsb. map.keySet() akan mengembalikan set berisi semua key di HashMap
            System.out.println(key + " -> " + map.get(key));
        }

        // Cek apakah ada key atau value tertentu
        System.out.println("Apakah ada key 'Dimas'? " + map.containsKey("Dimas"));
        System.out.println("Apakah ada value 100? " + map.containsValue(100));
    }
}
