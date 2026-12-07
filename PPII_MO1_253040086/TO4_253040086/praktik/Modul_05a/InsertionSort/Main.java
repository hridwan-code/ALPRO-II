package PPII_MO1_253040086.TO4_253040086.praktik.Modul_05a.InsertionSort;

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

  static int insertion(Barang [] data) {
    int banding = 0;
    for (int i = 1; i < data.length; i++) {
      Barang simpan = data[i];
      int j = i - 1;
      while (j > 0) {
        banding++;
        if (data[j - 1].id() <= simpan.id()) break;
        data[j] = data[j - 1];
        j--;
        }
      data[j] = simpan;
      }
    return banding;
    }
  }

