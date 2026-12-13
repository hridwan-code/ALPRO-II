package PPII_MO1_253040086.TO5_253040086.praktik.Modul_06a.TipeNode_Traversal;

import java.util.NoSuchElementException;
import java.util.StringJoiner;

public class Main {
  static final class Node {
    final int nilai;
    Node next;

    Node(int nilai, Node next) {
      this.nilai = nilai;
      this.next = next;
    }
  }

  static final class ListInt {
    private Node head;

    void addFirst(int nilai) {
      head = new Node(nilai, head);
    }
    
    int removeFirst() {
      throw new UnsupportedOperationException("TODO A5");
    }

    //traversal
    int peekFirst() {
      if (head == null) throw new NoSuchElementException();
      return head.nilai;
    }

    String isi() {
      var hasil = new StringJoiner(",","[","]");
      for (Node p = head; p != null; p = p.next) {
        hasil.add(Integer.toString(p.nilai));
      }
      return hasil.toString();
    }

    static final class StackInt {
      private final ListInt list = new ListInt();
      void push(int nilai) { list.addFirst(nilai); }
      int peek() { return list.peekFirst(); }
      
      int pop() {
        throw new UnsupportedOperationException("TODO A5");
      }
    }

    //Demonstrasi
    public static void main (String[] args) {
      var daftar =new ListInt();
      System.out.println(daftar.isi());
      daftar.addFirst(20);
      daftar.addFirst(10);
      System.out.println(daftar.isi());
      System.out.println("Hapus: " + daftar.removeFirst());
      System.out.println(daftar.isi());

      var stack = new StackInt();
      stack.push(4);
      stack.push(9);
      System.out.println("Puncak:" + stack.peek());
      System.out.println("Pop: " + stack.pop());
      System.out.println("Pop:" + stack.peek());
    }
  } 
}
