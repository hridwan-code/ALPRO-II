package PPII_MO1_253040086.TO3_253040086.Tugas_03.Bagian_2_Modul_04b.src;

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
    static void cekIndeks(String label, int harapan, int aktual) {
        String status = (harapan == aktual) ? "LULUS" : "GAGAL";
        System.out.printf("%s: %s | harapan=%d | aktual=%d%n",
                label, status, harapan, aktual);
    }
    static void cekIllegalArgument(String label, Buku[] data, String target) {
        try {
            int hasil = cariIndeksPertama(data, target);
            System.out.println(label + ": GAGAL | seharusnya IllegalArgumentException"
                    + " | aktual=" + hasil);
        } catch (IllegalArgumentException e) {
            System.out.println(label + ": LULUS | aktual=IllegalArgumentException");
        }
    }

    public static void main(String[] args) {
        Buku[] data = contoh();
        System.out.println("=== TUGAS 03 BAGIAN 2: DELAPAN UJI A2 ===");
        cekIndeks("A01 - B-12", 0, cariIndeksPertama(data, "B-12"));
        cekIndeks("A02 - B-07 duplikat", 1,
                cariIndeksPertama(data, "B-07"));
        cekIndeks("A03 - B-99 hilang", -1,
                cariIndeksPertama(data, "B-99"));
        cekIndeks("A04 - array kosong", -1,
                cariIndeksPertama(new Buku[0], "B-07"));
        Buku[] dataB25 = {
            new Buku("B-12", "Algoritma", 2),
            new Buku("B-07", "Struktur Data", 4),
            null,
            new Buku("B-25", "Jaringan Komputer", 6)
        };
        cekIndeks("A05 - B-25 setelah null", 3,
                cariIndeksPertama(dataB25, "B-25"));
        cekIndeks("A06 - b-07 beda kapital", -1,
                cariIndeksPertama(data, "b-07"));
        cekIllegalArgument("A07 - array null", null, "B-07");
        cekIllegalArgument("A08 - target null", data, null);
    }
}
