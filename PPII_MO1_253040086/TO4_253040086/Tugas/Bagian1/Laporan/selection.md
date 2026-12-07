# Trace Selection Sort

Data awal:
24A, 16B, 24C, 12D

Selection Sort mencari ID terkecil, kemudian
menukarnya dengan posisi yang sedang dikerjakan.

| Langkah | Record dipilih | Posisi | Hasil |
|---|---|---|---|
| Awal | - | - | 24A, 16B, 24C, 12D |
| 1 | 12D | 0 | 12D, 16B, 24C, 24A |
| 2 | 16B | 1 | 12D, 16B, 24C, 24A |
| 3 | 24C | 2 | 12D, 16B, 24C, 24A |

## Hasil

12D, 16B, 24C, 24A

## Kesimpulan

Selection Sort pada contoh ini mengubah urutan
record dengan ID yang sama.

Awalnya 24A berada sebelum 24C, tetapi setelah
pengurutan 24C berada sebelum 24A.

Jadi, Selection Sort dengan pertukaran langsung
tidak selalu mempertahankan urutan record yang
memiliki ID sama.