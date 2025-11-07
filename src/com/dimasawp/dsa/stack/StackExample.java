package com.dimasawp.dsa.stack;

public class StackExample {
    // Stack -> LIFO (Last In First Out)
    private int[] stack;
    private int top;
    private int capacity;

    // Konstruktor
    public StackExample(int size){
        stack = new int[size];
        capacity = size;
        top = -1; // diset ke -1 sebagai penanda array masih kosong [-1, 0, 1, 2, ..]
    }

    // Tambah data
    public void push(int data){
        if (isFull()){
            System.out.println("Stack Penuh!");
            return;
        }
        stack[++top] = data;
    }

    // Hapus data (paling atas)
    public int pop(){
        if (isEmpty()){
            System.out.println("Stack Kosong!");
            return -1;
        }
        return stack[top--];
    }

    // Lihat data paling atas
    public int peek(){
        if (isEmpty()){
            System.out.println("Stack Kosong!");
            return -1;
        }
        return stack[top];
    }

    // Fungsi cek array kosong?
    public boolean isEmpty(){
        return top == -1;
    }

    // Fungsi cek array full?
    public boolean isFull(){
        return top == capacity - 1;
    }

    // Cetak stack
    public void printStack(){
        if (isEmpty()){
            System.out.println("Stack Kosong!");
            return;
        }

        System.out.print("Stack: ");
        for (int i = 0; i <= top; i++){
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        StackExample stack = new StackExample(5);

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.printStack();

        System.out.println("Element teratas: " + stack.peek());

        stack.pop();
        stack.printStack();

        System.out.println("Stack Kosong? " + stack.isEmpty());
    }
}
