package PPII_MO1_253040086.TO3_253040086.Modul_04b.src;

public class Main {
    record Buku(String id, String judul, int rak) {}
    static Buku[] contoh() {
        return new Buku[] {
            new Buku("B-12", "Algoritma", 2),
            new Buku("B-07", "Struktur Data", 4),
            null,
            new Buku("B-07", "Struktur Data Lanjut", 8)
        };
    }
    static int cariIndeksPertama(Buku[] data, String target) {
        if (data == null || target == null) {
            throw new IllegalArgumentException("Data atau target tidak boleh null");
        }
        for (int i = 0; i < data.length; i++) {
            Buku bukuSaatIni = data[i];
            if (bukuSaatIni == null) {
                continue;
            }
            if (target.equals(bukuSaatIni.id())) {
                return i;
            }
        }
        return -1;
    }
    static void cek(String label, int harapan, int aktual) {
        String status;
        if (harapan == aktual) {
            status = "LULUS";
        } else {
            status = "GAGAL";
        }
        System.out.printf("%s: %s | harapan=%d | aktual=%d%n",
                label, status, harapan, aktual);
    }
    public static void main(String[] args) {
        Buku[] data = contoh();
        cek("Awal", 0, cariIndeksPertama(data, "B-12"));
        cek("Duplikat", 1, cariIndeksPertama(data, "B-07"));
        cek("Hilang", -1, cariIndeksPertama(data, "B-99"));
        cek("Kosong", -1, cariIndeksPertama(new Buku[0], "B-07"));
    }
}
