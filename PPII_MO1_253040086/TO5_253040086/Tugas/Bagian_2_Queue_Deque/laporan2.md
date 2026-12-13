### Laporan Bagian 2: Queue dan Deque Array Melingkar

## Hasil Pengujian
- Q01 (Queue kapasitas 3: masuk 10, 20, 30; keluar; masuk 40): keluar 10, front 1, size 3, isi [20, 30, 40].
- Q02 (Queue kapasitas 1: masuk 0; masuk 7; keluar; keluar): masuk 7 ditolak (IllegalStateException), keluar 0, keluar lagi ditolak (NoSuchElementException).
- Q03 (Deque kapasitas 3: belakang 20, 30; depan 10; hapus belakang; hapus depan): isi awal [10, 20, 30], keluar 30 lalu 10, sisa [20].
- Q04 (Deque kosong hapus depan dan belakang): keduanya error NoSuchElementException, tetap kosong.
- Q05 (Deque kapasitas 1: depan -1; depan 7; hapus belakang; belakang 8; hapus depan): tambah 7 ditolak, keluar -1 lalu 8, kembali kosong.
- Q06 (Deque kapasitas 3: belakang 1, 2, 3; hapus depan 3x; depan 9): keluar 1, 2, 3; setelah tambah depan 9 posisi front 2, size 1, isi [9].
- Q07 (Kapasitas 0 dan -1): keduanya error IllegalArgumentException[cite: 3].

## Trace Q01 (Kapasitas 3)
1. enqueue(10): front 0, size 1, slot data[0], isi [10]
2. enqueue(20): front 0, size 2, slot data[1], isi [10, 20]
3. enqueue(30): front 0, size 3, slot data[2], isi [10, 20, 30]
4. dequeue(): front 1, size 2, slot data[0], keluar 10, isi [20, 30]
5. enqueue(40): front 1, size 3, slot data[0], isi [20, 30, 40][cite: 3]

## Perbandingan Geser dan Melingkar (Awal [10, 20, 30], lakukan 2x dequeue)
- Versi Geser: dequeue pertama menggeser 2 elemen, dequeue kedua menggeser 1 elemen. Total pindah 3 kali.
- Versi Melingkar: dequeue pertama pindah 0 elemen, dequeue kedua pindah 0 elemen. Total pindah 0 kali[cite: 4].

## Penjelasan dan Log Perbaikan
- Update pointer dibanding pindah elemen: Di array melingkar, isi array diam di tempat (0 pindah). Program cukup mengubah angka front dan size memakai modulo, jadi jauh lebih cepat daripada menggeser isi array[cite: 4].
- FIFO dibanding dua ujung: Queue (FIFO) hanya bisa masuk dari belakang dan keluar dari depan. Deque bebas masuk dan keluar dari depan maupun belakang[cite: 3, 4].
- Log perbaikan: Saat front bernilai 0 dan tambahDepan dipanggil, rumus (front - 1) % kapasitas menghasilkan angka minus (-1) dan menyebabkan error. Rumus diubah menjadi (front - 1 + kapasitas) % kapasitas supaya berputar ke indeks belakang (2) dan lolos uji Q06[cite: 3, 4].