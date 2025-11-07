package com.dimasawp.dsa.queue;

public class QueueExample {
    // Queue -> FIFO (First In First Out) [Circular Queue/Queue Lingkaran]
    // Misal capacity = 5, maka % capacity akan memastikan bahwa data hanya akan mengisi alamat [0, 1, 2, 3, 4] dan bila data awal [0] kosong dan akhir [4] sudah terisi, maka data yang baru ditambahkan lagi akan mengisi slot [0] lagi, jadi akan terus berulang.
    private int[] queue;
    private int front, rear, size, capacity;

    // Konstruktor
    public QueueExample(int capacity){
        this.capacity = capacity;
        queue = new int[capacity];
        front = 0;
        size = 0;
        rear = -1;
    }

    // Tambah data ke antrian
    public void enqueue(int data){
        if(isFull()){
            System.out.println("Queue penuh!");
            return;
        }
        rear = (rear + 1) % capacity;
        queue[rear] = data;
        size++;
    }

    // Hapus data dari antrian
    public int dequeue(){
        if (isEmpty()){
            System.out.println("Queue kosong!");
            return -1;
        }
        int data = queue[front];
        front = (front + 1) % capacity;
        size--;
        return data;
    }

    // Lihat data paling depan
    public int peek(){
        if (isEmpty()){
            System.out.println("Queue kosong!");
            return -1;
        }
        return queue[front];
    }

    // Fungsi cek array kosong?
    public boolean isEmpty(){
        return size == 0;
    }

    // Fungsi cek array penuh?
    public boolean isFull(){
        return size == capacity;
    }

    // Cetak Queue
    public void printQueue(){
        if (isEmpty()){
            System.out.println("Queue kosong!");
            return;
        }
        System.out.print("Queue: ");
        for (int i = 0; i < size; i++) {
            System.out.print(queue[(front + i) % capacity] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        QueueExample queue = new QueueExample(5);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.printQueue();

        System.out.println("Elemen terdepan: " + queue.peek());

        queue.dequeue();
        queue.printQueue();

        System.out.println("Queue kosong? " + queue.isEmpty());
    }
}
