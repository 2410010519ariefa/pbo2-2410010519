# P12 - Integrasi GUI dan Database dengan DAO (SiPerpus)

- Nama: Ariefa Salsabilla Azzahra
- NPM: 2410010519
- Kelas: 5B TI Reg Banjarmasin
- Mata kuliah: Pemrograman Berbasis Objek 2 (TIF1508), Pertemuan 12

## Deskripsi

Proyek ini adalah pengembangan `p10-mvc-siperpus`. Penyimpanan data buku dipindah dari memori (`BukuDaoMemori`) ke MySQL memakai `BukuDaoJdbc`. View dan controller tetap sama, hanya baris pembuatan DAO di `AplikasiBuku` yang diganti.

File yang ditambah atau diubah:

| File | Keterangan |
|---|---|
| `config/Database.java` | Baru. Membuka koneksi dari `config.properties` |
| `dao/DataAksesException.java` | Baru. Pembungkus `SQLException` |
| `dao/jdbc/BukuDaoJdbc.java` | Baru. Seluruh SQL tabel `buku` |
| `controller/BukuController.java` | Diubah. Setiap aksi dibungkus `jalankan()` |
| `AplikasiBuku.java` | Diubah. Memakai `new BukuDaoJdbc()` |

## Cara Menjalankan

1. Nyalakan MySQL di Laragon (Start All).
2. Pastikan database `pbo2_perpustakaan` dan tabel `buku` sudah ada.
3. Salin `config.example.properties` menjadi `config.properties`, lalu sesuaikan isinya.
4. Jalankan `AplikasiBuku.java` di NetBeans.

## Jawaban Eksperimen (Praktikum 6)

**1. Tambah buku, tutup aplikasi, jalankan lagi.**
Buku baru (`TES-001`) masih ada setelah aplikasi dibuka lagi. Di Pertemuan 10 data hilang saat aplikasi ditutup karena hanya disimpan di `List` dalam memori. Sekarang data disimpan di MySQL sehingga permanen.

**2. Hapus buku PBO-001.**
Penghapusan ditolak dengan pesan "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman." Detailnya: `Cannot delete or update a parent row: a foreign key constraint fails (pbo2_perpustakaan.peminjaman, CONSTRAINT fk_peminjaman_buku FOREIGN KEY (buku_id) REFERENCES buku (id))`.
Penolakan datang dari MySQL, karena buku itu masih dipakai di tabel `peminjaman` (foreign key). MySQL melempar `SQLIntegrityConstraintViolationException`, lalu `BukuDaoJdbc.hapus()` menangkapnya dan membungkusnya menjadi `DataAksesException` dengan kalimat yang mudah dipahami. Controller menampilkan pesan itu lewat `jalankan()` dan `view.tampilkanKesalahan()`, sedangkan bagian "Detail" berasal dari penyebab aslinya.

**3. Stop MySQL di Laragon, lalu klik Cari.**
Muncul pesan "Data buku gagal dibaca." dengan detail `Communications link failure`. Aplikasi tidak berhenti atau error, hanya menampilkan dialog kesalahan. Pesan pertama berasal dari method `query()` di `BukuDaoJdbc`, dan detailnya dari `SQLException` aslinya.

**4. UPDATE judul GIT-001 di HeidiSQL, lalu klik Cari.**
Judul langsung berubah menjadi "Pro Git Edisi 2". Alasannya, setiap klik Cari DAO menjalankan `SELECT` baru ke MySQL, dan aplikasi tidak menyimpan salinan data sendiri. Jadi apa pun yang ada di database langsung terbaca. Data sudah saya kembalikan ke "Pro Git".

**5. Ganti kembali ke `BukuDaoMemori.denganContoh()`, MySQL dimatikan.**
Aplikasi tetap berjalan dan menampilkan 5 buku contoh, karena `BukuDaoMemori` memakai `List` di memori dan tidak memakai MySQL sama sekali. Ini juga membuktikan view dan controller tidak perlu diubah saat berganti DAO. Baris sudah saya kembalikan ke `new BukuDaoJdbc()`.

## Jawaban Pertanyaan Refleksi

1. **Kenapa cukup mengubah satu baris?** Karena `AplikasiBuku` dan controller hanya mengenal interface `BukuDao`. Implementasinya (memori atau JDBC) cukup diganti di baris pembuatan DAO.
2. **Keuntungan membungkus `SQLException` jadi `DataAksesException`?** Interface DAO tidak bergantung pada JDBC dan tidak perlu menulis `throws SQLException`. Kegagalan bisa ditangkap di satu tempat (`jalankan()`) dan diubah menjadi pesan yang ramah untuk pengguna.
3. **Kenapa cek kode ganda di controller walau ada UNIQUE?** Agar pengguna mendapat pesan yang jelas dan dialog dibuka lagi dengan isian sebelumnya, tanpa mengetik ulang. Constraint UNIQUE di MySQL tetap menjadi pengaman terakhir.
4. **Kelas yang diuji ulang jika struktur tabel `buku` berubah?** Terutama `BukuDaoJdbc` (query dan `keBuku`), lalu `Buku` serta bagian tampilan kalau kolomnya ikut ditampilkan.

## Deklarasi Penggunaan AI

Saya memakai Claude (Anthropic) untuk memandu langkah praktikum satu per satu, membantu menyiapkan skrip SQL contoh untuk database `pbo2_perpustakaan`, dan membantu menyusun README ini. Kode mengikuti modul praktikum. Eksperimen saya jalankan sendiri dan hasilnya berasal dari layar saya.
