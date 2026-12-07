package PPII_MO1_253040086.TO3_253040086.Modul_04a.src;

public class Main {
  record Barang(String id, String nama, int stok) {}
    static Barang[] contoh() {
        return new Barang[] {
            new Barang("A-14", "Kabel", 8),
            new Barang("A-03", "Adaptor", 3),
            new Barang("A-21", "Mouse", 5),
            new Barang("A-03", "Adaptor USB-C", 2)
        };
    }
    static int indeksPertama(Barang[] data, String target) {
        if (data == null || target == null) {
            throw new IllegalArgumentException("Data atau target tidak boleh null");
        }
        for (int i = 0; i < data.length; i++) {
            Barang barangSaatIni = data[i];
            if (barangSaatIni == null) {
                continue;
            }
            if (target.equals(barangSaatIni.id())) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Barang[] data = contoh();
        int posisi = indeksPertama(data, "A-03");
        System.out.println("Indeks A-03: " + posisi);
        if (posisi >= 0) {
            System.out.println("Nama: " + data[posisi].nama());
        }
        int hilang = indeksPertama(data, "A-99");
        System.out.println("Hilang: " + hilang);
        int kosong = indeksPertama(new Barang[0], "A-03");
        System.out.println("Kosong: " + kosong);
    }
}
