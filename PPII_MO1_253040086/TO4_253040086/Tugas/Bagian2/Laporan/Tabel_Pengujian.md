# Tabel Pengujian Bagian 2

Pengujian dilakukan menggunakan Linear Search
dan Binary Search.

Format hasil:
Indeks / Jumlah Pembandingan

| ID | Pengujian | Linear | Biner |
|---|---|---|---|
| A01 | Target 31 | 3/4 | 3/2 |
| A02 | Target 30 | -1/5 | -1/2 |
| A03 | Target 42 | 4/5 | 4/3 |
| A04 | Target 17 | 0/1 | 0/2 |
| A05 | Array kosong | -1/0 | -1/0 |
| A06 | Satu record ID 25 | 0/1 | 0/1 |
| A07 | Satu record ID 25, target 24 | -1/1 | -1/1 |
| A08 | Tiga record ID 17 | 0/1 | 1/1 |

## Pemeriksaan Tambahan

- Urutan ID setelah sorting: 17, 17, 25, 31, 42.
- Adaptor A tetap sebelum Adaptor B.
- Semua record tetap ada setelah sorting.
- Biaya sorting: 9 pembandingan.
- Array kosong dan satu elemen memiliki
  biaya sorting 0.