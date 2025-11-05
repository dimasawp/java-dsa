package com.dimasawp.dsa.linkedlist;

public class LinkedListExample {
    Node head;

    // Tambah diakhir
    public void add(int data){
        Node newNode = new Node(data);
        if (head == null){ // Kalau list masih kosong
            head = newNode;
            return;
        }

        Node current = head; // Mulai dari awal
        while (current.next != null){ // Cari ujungnya
            current = current.next;
        }
        current.next = newNode; // Tambahkan node baru di ujung
    }

    // Tambah node baru di awal
    public void addFirst(int data){
        Node newNode = new Node(data);
        newNode.next = head; // Head lama di taruh di newNode.next
        head = newNode; // Head sekarang diisi newNode yang berisi data baru tsb
    }

    // Hapus node
    public void delete(int data){
        if (head == null) return;

        // Kalau data yang akan dihapus adalah data head, maka head dipindahkan ke node berikutnya
        if (head.data == data){
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.data != data){
            current = current.next;
        }

        // jika ditemukan, lewati node yang dihapus
        if (current.next != null){
            current.next = current.next.next;
        }
    }

    // Search node data
    public boolean search(int data){
        Node current = head;
        while (current != null){
            if (current.data == data) return true;
            current = current.next;
        }
        return false;
    }

    // Hitung jumlah node
    public int size(){
       int count = 0;
       Node current = head;
       while (current != null){
           count++;
           current = current.next;
       }
       return count;
    }

    // Cetak semua node
    public void printList(){
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedListExample list = new LinkedListExample();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        System.out.println("LinkedList:");
        list.printList();

        System.out.println("Tambahkan diawal: ");
        list.addFirst(5);
        list.printList();

        System.out.println("Hapus 30: ");
        list.delete(30);
        list.printList();

        System.out.println("Cari 20: " + list.search(20));
        System.out.println("Ukuran List Saat ini: " + list.size());
    }
}
