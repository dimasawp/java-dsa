package com.dimasawp.dsa.linkedlist;

public class DoublyLinkedListExample {
    DNode head;

    public void add(int data){
        DNode newNode = new DNode(data);
        if (head == null){
            head = newNode;
            return;
        }

        DNode current = head;
        while (current.next != null){
            current = current.next;
        }
        current.next = newNode;
        newNode.prev = current;
    }

    public void printForward(){
        DNode current = head;
        System.out.print("Forward: ");
        while (current != null){
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void printBackward(){
        if (head == null) return;

        DNode current = head;
        while (current.next != null) {
            current = current.next;
        }

        System.out.print("Backward: ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.prev;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        DoublyLinkedListExample list = new DoublyLinkedListExample();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        list.printForward();
        list.printBackward();
    }
}
