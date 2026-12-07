# Analisis Bagian 2

## Perbandingan Linear Search dan Binary Search

### A01 - Target 31

Linear Search membutuhkan 4 pembandingan
karena harus memeriksa data dari awal.

Binary Search hanya membutuhkan 2 pembandingan
karena pencarian dimulai dari bagian tengah.

### A04 - Target 17

Linear Search hanya membutuhkan 1 pembandingan
karena target berada di indeks pertama.

Binary Search membutuhkan 2 pembandingan
karena harus memeriksa bagian tengah terlebih
dahulu sebelum menemukan target.

### A05 - Array Kosong

Kedua metode langsung menghasilkan -1 karena
tidak ada data yang bisa dicari.

### A08 - Data Duplikat

Insertion Sort tetap mempertahankan urutan
record A, B, dan C.

Linear Search menemukan data pada indeks 0,
sedangkan Binary Search menemukannya pada
indeks 1.

Keduanya hanya membutuhkan 1 pembandingan.

## Kesimpulan

Binary Search dapat mencari data dengan lebih
sedikit pembandingan jika data sudah terurut.

Namun, Linear Search juga bisa lebih cepat
jika data yang dicari berada di bagian awal.

Pada tugas ini, biaya Insertion Sort adalah
9 pembandingan. Biaya tersebut dihitung
terpisah dari biaya pencarian.

Menurut hasil pengujian, pengurutan lebih
cocok dilakukan jika data akan dicari berkali-kali.

Sumber: PDF Tugas Pertemuan 4.