package PPII_MO1_253040086.TO5_253040086.praktik.Modul_06b.representasi;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class Main {
  static final class DequeInt {
    private final int[] data;
    private int front;
    private int size;

    DequeInt(int kapasistas) {
      if (kapasistas <= 0) 
        throw new IllegalArgumentException("Kapasitas harus positif");
      data = new int[kapasistas];
    }
  

    //helper index
    private int slot(int offset) {
        return (int) ((front + (long) offset) % data.length);
    }

    private void cekIsi() {
      if (size == 0) throw new NoSuchElementException();
    }

    private void cekRuang() {
      if (size == data.length) {
        throw new IllegalStateException("Deque penuh");
      }
  }
  }
}


