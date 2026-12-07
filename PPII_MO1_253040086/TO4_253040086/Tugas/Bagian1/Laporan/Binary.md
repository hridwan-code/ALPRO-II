# Trace Binary Search

Data yang digunakan adalah hasil Insertion Sort:

[12, 16, 24, 24]

Titik tengah dihitung dengan pembulatan ke bawah.

## Target 16

| Kiri | Kanan | Tengah | ID Tengah | Keputusan |
|---|---|---|---|---|
| 0 | 3 | 1 | 16 | Ditemukan |

Hasil: indeks 1.

## Target 20

| Kiri | Kanan | Tengah | ID Tengah | Keputusan |
|---|---|---|---|---|
| 0 | 3 | 1 | 16 | Cari ke kanan |
| 2 | 3 | 2 | 24 | Cari ke kiri |

Hasil: Tidak ditemukan (-1).

## Target 24

| Kiri | Kanan | Tengah | ID Tengah | Keputusan |
|---|---|---|---|---|
| 0 | 3 | 1 | 16 | Cari ke kanan |
| 2 | 3 | 2 | 24 | Ditemukan |

Hasil: indeks 2.

## Kesimpulan

Binary Search mencari data dengan membagi
bagian pencarian menjadi lebih kecil.

Data harus diurutkan terlebih dahulu agar
pencarian bisa berjalan dengan benar.

Jika terdapat ID yang sama, program cukup
menemukan salah satu indeks yang cocok.