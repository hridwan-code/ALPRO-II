# Trace Insertion Sort

Data awal:
24A, 16B, 24C, 12D

Pengurutan dilakukan berdasarkan angka ID.

| Langkah | Record | Perbandingan | Posisi | Hasil |
|---|---|---|---|---|
| Awal | - | - | - | 24A, 16B, 24C, 12D |
| 1 | 16B | 24 > 16 | 0 | 16B, 24A, 24C, 12D |
| 2 | 24C | 24 > 24 (salah) | 2 | 16B, 24A, 24C, 12D |
| 3 | 12D | 24 > 12, 24 > 12, 16 > 12 | 0 | 12D, 16B, 24A, 24C |

## Hasil

12D, 16B, 24A, 24C

## Kesimpulan

Insertion Sort tetap mempertahankan urutan
record yang memiliki ID sama. Pada contoh ini,
24A tetap berada sebelum 24C.

Hal ini karena proses pemindahan hanya dilakukan
jika ID sebelumnya lebih besar dari ID yang
sedang dimasukkan.