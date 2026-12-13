package PPII_MO1_253040086.TO5_253040086.Tugas.Bagian_1_LinkedList_Stack;

import java.util.NoSuchElementException;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

class LinkedListSederhana {
    Node head;

    void sisipDepan(int data) {
        Node baru = new Node(data);
        baru.next = head;
        head = baru;
    }

    int bacaDepan() {
        if (head == null) throw new NoSuchElementException();
        return head.data;
    }

    int hapusKepala() {
        if (head == null) throw new NoSuchElementException();
        int nilai = head.data;
        head = head.next;
        return nilai;
    }

    void tampilkan() {
        Node bantu = head;
        System.out.print("[");
        while (bantu != null) {
            System.out.print(bantu.data);
            if (bantu.next != null) System.out.print(", ");
            bantu = bantu.next;
        }
        System.out.println("]");
    }
}

class StackSederhana {
    Node top;

    void push(int data) {
        Node baru = new Node(data);
        baru.next = top;
        top = baru;
    }

    int peek() {
        if (top == null) throw new NoSuchElementException();
        return top.data;
    }

    int pop() {
        if (top == null) throw new NoSuchElementException();
        int nilai = top.data;
        top = top.next;
        return nilai;
    }
}

public class Main {
    public static void main(String[] args) {
        LinkedListSederhana list = new LinkedListSederhana();
        list.sisipDepan(20);
        list.sisipDepan(10);
        list.tampilkan();
        System.out.println(list.hapusKepala());
        list.tampilkan();

        StackSederhana stack = new StackSederhana();
        stack.push(4);
        stack.push(9);
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
    }
}
