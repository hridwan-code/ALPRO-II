package PPII_MO1_253040086.TO4_253040086.Tugas.Bagian1.src;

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
            return id + nama;
        }
    }
    static Record[] salin(Record[] data) {
        return Arrays.copyOf(data, data.length);
    }

    static void tampilkan(String label, Record[] data) {
        System.out.print(label + ": ");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i]);
            if (i < data.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    static void insertionSort(Record[] data) {
        for (int i = 1; i < data.length; i++) {
            Record kunci = data[i];
            int j = i - 1;
            while (j >= 0 && data[j].id > kunci.id) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = kunci;
        }
    }


    static void selectionSort(Record[] data) {
        for (int i = 0; i < data.length - 1; i++) {
            int indeksMinimum = i;
            for (int j = i + 1; j < data.length; j++) {
                if (data[j].id < data[indeksMinimum].id) {
                    indeksMinimum = j;
                }
            }
            if (indeksMinimum != i) {
                Record sementara = data[i];
                data[i] = data[indeksMinimum];
                data[indeksMinimum] = sementara;
            }
        }
    }

    static int binarySearch(Record[] data, int target) {
        int kiri = 0;
        int kanan = data.length - 1;
        while (kiri <= kanan) {
            int tengah = kiri + (kanan - kiri) / 2;
            if (data[tengah].id == target) {
                return tengah;
            }
            if (data[tengah].id < target) {
                kiri = tengah + 1;
            } else {
                kanan = tengah - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Record[] latihan = {
            new Record(24, "A"),
            new Record(16, "B"),
            new Record(24, "C"),
            new Record(12, "D")
        };
        Record[] hasilInsertion = salin(latihan);
        Record[] hasilSelection = salin(latihan);
        tampilkan("Data awal", latihan);
        insertionSort(hasilInsertion);
        selectionSort(hasilSelection);
        tampilkan("Hasil insertion", hasilInsertion);
        tampilkan("Hasil selection", hasilSelection);
        int[] target = {16, 20, 24};
        for (int nilai : target) {
            int indeks = binarySearch(hasilInsertion, nilai);
            System.out.println("Target " + nilai + " -> "
                + (indeks >= 0
                ? "ditemukan pada indeks " + indeks
                : "tidak ditemukan"));
        }
        Record[] kosong = {};
        Record[] satu = {
            new Record(7, "X")
        };
        System.out.println(
            "Uji array kosong: " + binarySearch(kosong, 7)
        );
        System.out.println(
            "Uji satu elemen: " + binarySearch(satu, 7)
        );
    }
}


