package PPII_MO1_253040086.TO4_253040086.Tugas.Bagian2.src;

import java.util.Arrays;

public class Main {

    static class Record {
        int id;
        String nama;
        Record(int id, String nama) {
            this.id = id;
            this.nama = nama;
        }
        @Override
        public String toString() {
            return nama + "(" + id + ")";
        }
    }

    static class SearchResult {
        int indeks;
        int perbandingan;
        SearchResult(int indeks, int perbandingan) {
            this.indeks = indeks;
            this.perbandingan = perbandingan;
        }
        @Override
        public String toString() {
            return indeks + "/" + perbandingan;
        }
    }

    static class SortResult {
        int perbandingan;
        SortResult(int perbandingan) {
            this.perbandingan = perbandingan;
        }
    }

    // Insertion Sort
    static SortResult insertionSort(Record[] data) {
        int jumlahBanding = 0;
        for (int i = 1; i < data.length; i++) {
            Record kunci = data[i];
            int j = i - 1;
            while (j >= 0) {
                jumlahBanding++;
                if (data[j].id > kunci.id) {
                    data[j + 1] = data[j];
                    j--;
                } else {
                    break;
                }
            }
            data[j + 1] = kunci;
        }
        return new SortResult(jumlahBanding);
    }

    // Linear Search
    static SearchResult linearSearch(Record[] data, int target) {
        int jumlahBanding = 0;
        for (int i = 0; i < data.length; i++) {
            jumlahBanding++;
            if (data[i].id == target) {
                return new SearchResult(i, jumlahBanding);
            }
        }
        return new SearchResult(-1, jumlahBanding);
    }

    // Binary Search
    static SearchResult binarySearch(Record[] data, int target) {
        int kiri = 0;
        int kanan = data.length - 1;
        int jumlahBanding = 0;
        while (kiri <= kanan) {
            int tengah = kiri + (kanan - kiri) / 2;
            jumlahBanding++;
            if (data[tengah].id == target) {
                return new SearchResult(tengah, jumlahBanding);
            } else if (data[tengah].id < target) {
                kiri = tengah + 1;
            } else {
                kanan = tengah - 1;
            }
        }
        return new SearchResult(-1, jumlahBanding);
    }

    static void cetakHasil(
        String kode,
        Record[] data,
        int target
    ) {
        SearchResult linear = linearSearch(data, target);
        SearchResult biner = binarySearch(data, target);
        System.out.println(
            kode + " target " + target
            + " | Linear " + linear
            + " | Biner " + biner
        );
    }

    static Record[] dataUtamaContoh() {
        return new Record[] {
            new Record(31, "Record 31"),
            new Record(17, "Adaptor A"),
            new Record(42, "Record 42"),
            new Record(25, "Record 25"),
            new Record(17, "Adaptor B")
        };
    }

    static void cetakArray(
        String label,
        Record[] data
    ) {
        System.out.println(
            label + ": " + Arrays.toString(data)
        );
    }

    public static void main(String[] args) {
        Record[] data = dataUtamaContoh();
        cetakArray("Data awal", data);
        // Sorting dilakukan satu kali
        SortResult biayaSort = insertionSort(data);
        cetakArray("Setelah insertion", data);
        System.out.println(
            "Biaya sorting terpisah: "
            + biayaSort.perbandingan
            + " pembandingan ID"
        );

        // A01 - A04
        cetakHasil("A01", data, 31);
        cetakHasil("A02", data, 30);
        cetakHasil("A03", data, 42);
        cetakHasil("A04", data, 17);
        // A05: Array kosong
        Record[] kosong = {};
        System.out.println(
            "A05 target 42 | Linear "
            + linearSearch(kosong, 42)
            + " | Biner "
            + binarySearch(kosong, 42)
        );
        // A06: Satu record cocok
        Record[] satuCocok = {
            new Record(25, "Record tunggal")
        };
        System.out.println(
            "A06 target 25 | Linear "
            + linearSearch(satuCocok, 25)
            + " | Biner "
            + binarySearch(satuCocok, 25)
        );
        // A07: Satu record tidak cocok
        Record[] satuTidakCocok = {
            new Record(25, "Record tunggal")
        };
        System.out.println(
            "A07 target 24 | Linear "
            + linearSearch(satuTidakCocok, 24)
            + " | Biner "
            + binarySearch(satuTidakCocok, 24)
        );
        // A08: Tiga record dengan ID sama
        Record[] duplikat = {
            new Record(17, "A"),
            new Record(17, "B"),
            new Record(17, "C")
        };
        SortResult biayaDuplikat = insertionSort(duplikat);
        cetakArray("A08 setelah insertion", duplikat);
        System.out.println(
            "A08 target 17 | Linear "
            + linearSearch(duplikat, 17)
            + " | Biner "
            + binarySearch(duplikat, 17)
        );
        System.out.println(
            "Biaya sorting A08: "
            + biayaDuplikat.perbandingan
        );
    }
}
