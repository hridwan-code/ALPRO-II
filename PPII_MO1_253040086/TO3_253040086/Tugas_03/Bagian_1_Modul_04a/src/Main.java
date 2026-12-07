package PPII_MO1_253040086.TO3_253040086.Tugas_03.Bagian_1_Modul_04a.src;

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
    static void cek(String label, int harapan, int aktual) {
        String status = (harapan == aktual) ? "LULUS" : "GAGAL";
        System.out.printf("%s: %s | harapan=%d | aktual=%d%n",
                label, status, harapan, aktual);
    }
    public static void main(String[] args) {
        Barang[] data = contoh();
        System.out.println("=== TUGAS 03 BAGIAN 1: DATA BARANG ===");
        cek("Cari A-14", 0, indeksPertama(data, "A-14"));
        cek("Cari a-03 (beda kapital)", -1, indeksPertama(data, "a-03"));
        Barang[] dataDenganNull = {
            new Barang("A-14", "Kabel", 8),
            null,
            new Barang("A-03", "Adaptor", 3)
        };
        cek("Cari A-03 setelah slot null", 2,
                indeksPertama(dataDenganNull, "A-03"));
        cek("Cari A-21", 2, indeksPertama(data, "A-21"));
        cek("Cari A-99 (hilang)", -1, indeksPertama(data, "A-99"));
    }
}
