package PPII_MO1_253040086.TO4_253040086.praktik.Modul_05a.SelectionSort;

public class Main {
    record Barang(int id, String nama){}
  record Hasil(int indeks, int banding){}

  static Barang[] contoh() {
    return new Barang[]{
      new Barang(42, "Kabel"),
      new Barang(17, "Adaptor A"),
      new Barang(31, "Mouse"),
      new Barang(17, "Adaptor B"),
      new Barang(25, "Hub")
    };
  }

  static int selection(Barang [] data) {
    for (int i = 0; i < data.length - 1; i++) {
      int minimum = i;
      for (int j = i + 1; j < data.length; j++) {
        if (data[j].id() < data[minimum].id()) {
          minimum = j;
        }
      }
      Barang simpan = data[minimum];
      data[minimum] = data[i];
      data[i] = simpan;
    }
    return 0;
  }
  
  static Hasil biner (Barang [] data, int target) {
    int kiri = 0;
    int kanan = data.length - 1;
    int banding = 0;
    while (kiri <= kanan) {
      int tengah = kiri + (kanan - kiri) / 2;
      banding++;
      int cmp = Integer.compare(data[tengah].id(), target);
      if (cmp == 0) return new Hasil (tengah, banding);
      if (cmp < 0) kiri = tengah + 1;
      else kanan = tengah - 1;
    }
    return new Hasil(-1, banding);
  }
}
