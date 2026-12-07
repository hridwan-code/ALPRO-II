# Praktikum Pemrograman II

Folder ini berisi source code dan laporan untuk Modul 04a, Modul 04b, serta Tugas 03. Setiap bagian dibuat dalam folder terpisah karena semuanya menggunakan nama class `Main`.

## Isi folder

```text
Praktikum_Pemrograman_II/
├── Modul_04a/
│   ├── src/Main.java
│   └── laporan/Laporan_Modul_04a.docx
├── Modul_04b/
│   ├── src/Main.java
│   └── laporan/Laporan_Modul_04b.docx
└── Tugas_03/
    ├── Bagian_1_Modul_04a/
    │   └── src/Main.java
    ├── Bagian_2_Modul_04b/
    │   └── src/Main.java
    └── laporan/Laporan_Tugas_03.docx
```

## Menjalankan program

Buka terminal di folder utama `Praktikum_Pemrograman_II`, lalu jalankan perintah sesuai program yang ingin dicoba.

**Modul 04a**

```bash
cd Modul_04a
javac --release 17 -d out src/Main.java
java -cp out Main
```

**Modul 04b**

```bash
cd Modul_04b
javac --release 17 -d out src/Main.java
java -cp out Main
```

**Tugas 03 – Bagian 1**

```bash
cd Tugas_03/Bagian_1_Modul_04a
javac --release 17 -d out src/Main.java
java -cp out Main
```

**Tugas 03 – Bagian 2**

```bash
cd Tugas_03/Bagian_2_Modul_04b
javac --release 17 -d out src/Main.java
java -cp out Main
```

Perintah kompilasi akan membuat folder `out` secara otomatis. Kalau menggunakan VS Code, folder program yang ingin dijalankan bisa dibuka terlebih dahulu, kemudian jalankan file `Main.java`.

## Gambaran program

- **Modul 04a:** menyimpan data barang menggunakan record, kemudian mencari barang berdasarkan ID. Data contoh berisi ID yang sama pada dua barang.
- **Modul 04b:** mencari buku berdasarkan ID. Data contoh memiliki ID duplikat dan satu slot kosong (`null`).
- **Tugas 03 Bagian 1:** menguji pencarian barang untuk beberapa kondisi, termasuk ID yang tidak ditemukan, perbedaan huruf besar-kecil, dan slot kosong.
- **Tugas 03 Bagian 2:** menguji pencarian buku dengan delapan kasus yang tercantum pada lembar tugas.

## Catatan

Pencarian dilakukan dari indeks awal ke indeks berikutnya. Program mengembalikan indeks pertama yang ID-nya cocok, atau `-1` jika data tidak ditemukan. Slot `null` dilewati. Perbandingan ID menggunakan `equals()`, jadi huruf besar dan kecil dibedakan.

Sebelum dikumpulkan, periksa kembali source code dan laporan. Isi identitas pada laporan, lalu tambahkan screenshot hasil program yang dijalankan dari komputer sendiri jika diminta dosen. Untuk bagian sumber atau bantuan, sesuaikan dengan proses pengerjaan yang sebenarnya dan ketentuan kelas.
