### Laporan Bagian 1: Linked List dan Stack

## Hasil Pengujian 
L01 (List kosong): tampil [], baca depan & hapus depan muncul error NoSuchElementException.
L02 (Sisip 0, hapus depan): keluar 0, list jadi kosong [].
L03 (Sisip 20 lalu 10, hapus depan): awal [10, 20], keluar 10, sisa [20].
L04 (Sisip -3 dua kali, hapus sekali): keluar -3, sisa [-3].
L05 (Stack push 4 & 9, peek, pop 2x): peek 9, pop 9 lalu 4, stack kosong.
L06 (Stack kosong peek & pop, lalu push -1 & pop): awalnya error NoSuchElementException, setelah diisi lalu di-pop keluar -1.
Diagram Keadaan head dan next
Sebelum sisip 10: head -> [20 | null]
Sesudah sisip 10: head -> [10 | next] -> [20 | null]
Sesudah hapus depan: head -> [20 | null]
Keadaan 1 node jadi kosong (L02): head -> [0 | null] berubah jadi head -> null ([]).

## Penjelasan
Kenapa pop mengikuti LIFO: Karena setiap data baru (push) selalu ditaruh di posisi paling atas (top), dan pop selalu mengambil dari top tersebut lalu memindahkan top ke node di bawahnya (top.next). Jadi yang terakhir masuk pasti keluar duluan.
Traversal tanpa memindahkan head: Saat mencetak isi list, program memakai variabel sementara (bantu = head) supaya posisi head asli tetap diam di depan dan data di belakangnya tidak hilang.