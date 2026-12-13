package PPII_MO1_253040086.TO5_253040086.Tugas.Bagian_2_Queue_Deque;

import java.util.NoSuchElementException;

interface QueueInt {
    void enqueue(int item);
    int dequeue();
}

class DequeMelingkar implements QueueInt {
    int[] data;
    int front = 0;
    int size = 0;
    int kapasitas;

    DequeMelingkar(int kapasitas) {
        if (kapasitas <= 0) throw new IllegalArgumentException();
        this.kapasitas = kapasitas;
        this.data = new int[kapasitas];
    }

    void tambahDepan(int item) {
        if (size == kapasitas) throw new IllegalStateException();
        front = (front - 1 + kapasitas) % kapasitas;
        data[front] = item;
        size++;
    }

    void tambahBelakang(int item) {
        if (size == kapasitas) throw new IllegalStateException();
        int belakang = (front + size) % kapasitas;
        data[belakang] = item;
        size++;
    }

    int hapusDepan() {
        if (size == 0) throw new NoSuchElementException();
        int item = data[front];
        front = (front + 1) % kapasitas;
        size--;
        return item;
    }

    int hapusBelakang() {
        if (size == 0) throw new NoSuchElementException();
        int belakang = (front + size - 1) % kapasitas;
        int item = data[belakang];
        size--;
        return item;
    }

    public void enqueue(int item) { tambahBelakang(item); }
    public int dequeue() { return hapusDepan(); }

    void tampilkan() {
        System.out.print("[");
        for (int i = 0; i < size; i++) {
            System.out.print(data[(front + i) % kapasitas]);
            if (i < size - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}

public class Main {
    public static void main(String[] args) {
        DequeMelingkar q = new DequeMelingkar(3);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println(q.dequeue());
        q.enqueue(40);
        q.tampilkan();

        DequeMelingkar d = new DequeMelingkar(3);
        d.tambahBelakang(20);
        d.tambahBelakang(30);
        d.tambahDepan(10);
        d.tampilkan();
        System.out.println(d.hapusBelakang());
        System.out.println(d.hapusDepan());
        d.tampilkan();
    }
}

