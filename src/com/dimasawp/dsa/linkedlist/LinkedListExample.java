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
    }
}
