# P14 - Transaksi, Laporan, dan Uji Kegunaan (SiPerpus)

- Nama: Ariefa Salsabilla Azzahra
- NPM: 2410010519
- Kelas: 5B TI Reg Banjarmasin
- Mata kuliah: Pemrograman Berbasis Objek 2 (TIF1508), Pertemuan 14

## Deskripsi

Pengembangan SiPerpus dari P12 dan P13. Aplikasi sekarang memakai jendela utama bertab (Buku, Anggota, Peminjaman, Laporan). Transaksi pinjam dan kembali berjalan lewat `PeminjamanService`, dan data dibaca dari MySQL lewat DAO JDBC.

- Tugas 1: ekspor tabel laporan ke CSV (`EksporCsv`, diuji dengan `EksporCsvTest`).
- Tugas 2: halaman laporan dengan dua tab, yaitu daftar peminjaman (JOIN, penyaring tanggal dan status, ekspor CSV, cetak) dan rekap per buku (GROUP BY).
- Tampilan `PanelPeminjaman`, `PanelLaporan`, dan `JendelaUtama` dibuat sebagai Form (punya file `.form`).

## Hasil Test

Semua test lulus: 12 `PeminjamanServiceTest`, 17 `ValidatorTest`, 7 `FormatTest`, dan 3 `EksporCsvTest`, total 39.

![Panel Test Results: 39 test lulus](screenshots/39-test-lulus.png)

## Jawaban Eksperimen Praktikum 6

**1. `IS NULL` diganti `= NULL` pada `LaporanDaoJdbc.peminjamanAktif`.**
Tabel "Buku yang belum dikembalikan" di halaman Peminjaman menjadi kosong dan tulisan di bawahnya "0 buku belum dikembalikan", tanpa pesan kesalahan. Penyebabnya, `NULL` berarti nilai tidak diketahui, sehingga perbandingan `= NULL` tidak pernah bernilai benar dan tidak ada baris yang lolos. Untuk memeriksa nilai kosong harus memakai `IS NULL`. Kode sudah dikembalikan seperti semula.

**2. Meminjamkan buku ke anggota yang sama sampai empat kali.**
Siti Rahmah berhasil meminjam BD-001, GIT-001, dan JRK-001 (jatuh tempo 31/12/2026). Peminjaman keempat (RPL-001) ditolak dengan peringatan "Siti Rahmah sudah meminjam 3 buku. Kembalikan salah satu buku terlebih dahulu." Pesan ini dibuat oleh kelas `PeminjamanService`, yang melempar `AturanPeminjamanException` ketika jumlah pinjaman aktif sudah mencapai `BATAS_PINJAM` (3). `PeminjamanController` menangkapnya dan menampilkannya lewat `view.tampilkanPeringatan`.

**3. Mengembalikan buku setelah jatuh tempo, lalu membuka tab Buku.**
"Pro Git" (GIT-001) dikembalikan dengan tanggal 05/01/2027 dari jatuh tempo 31/12/2026, terlambat 5 hari, sehingga dendanya Rp5.000. Stok GIT-001 di tab Buku naik menjadi 3 tanpa menekan tombol apa pun. Alasannya, `PeminjamanService.kembalikan` langsung menambah stok buku di database, dan setiap tab dibuka `JendelaUtama` menjalankan aksi `segarkan` milik controllernya sehingga data dimuat ulang dari database.

## Jawaban Eksperimen Tugas 2

**1. Laporan 01/09/2026 sampai 30/09/2026 dengan status Terlambat.**
Hasilnya 3 transaksi dengan total denda Rp0 (Nur Aisyah, Ahmad Fauzi, dan Rizky Pratama). Peminjaman nomor 8 (Budi Santoso, BD-001) tidak ikut karena sudah saya kembalikan pada eksperimen 3 dengan denda Rp95.000. Status Terlambat dihitung terhadap tanggal acuan, yaitu hari ini (`LocalDate.now()`): peminjaman yang belum dikembalikan dan jatuh temponya sebelum hari ini. Karena acuannya hari ini, hasilnya bisa berbeda jika dicoba di hari lain. Misalnya pada tanggal sebelum jatuh tempo, peminjaman yang sama masih berstatus Dipinjam. Denda tetap Rp0 karena denda baru dihitung ketika buku dikembalikan.

**2. Ekspor CSV lalu dibuka di Excel.**
Laporan September 2026 dengan status Semua status menghasilkan 8 baris, dan di Excel kolom-kolomnya terpisah dengan benar. Kolom Denda terbaca sebagai angka (0, 3000, 95000, rata kanan, bukan teks seperti Rp3.000), karena `EksporCsv` menulis nilai asli dari `TableModel`. Jadi kolom Denda dapat dijumlahkan dengan rumus `SUM`. Catatan: sebelum kolom dilebarkan, tanggal tampil sebagai ####### dan NPM tampil sebagai 2,41E+09 karena Excel menganggap NPM 10 digit sebagai angka. Itu perilaku Excel, bukan kesalahan file.

**3. Cetak ke Microsoft Print to PDF.**
Judul di bagian atas halaman berbunyi "SiPerpus, Daftar Peminjaman 01/09/2026 sampai 30/09/2026" dan nomor halaman di bagian bawah berbunyi "Halaman 1". Beberapa isi kolom terpotong (misalnya NPM dan Status) karena lebar kolom mengikuti lebar jendela saat mencetak. Sebaiknya jendela diperlebar sebelum mencetak.

## Deklarasi Penggunaan AI

Saya memakai Claude (Anthropic) untuk memandu langkah praktikum satu per satu, menulis beberapa kelas yang dipakai modul tetapi kodenya tidak tersedia (`RekapBuku`, `LaporanDao`, `AnggotaDaoJdbc`, `BarisLaporanTableModel`, `RupiahRenderer`, serta method pada `PanelPeminjaman` dan `PanelLaporan`), membuatkan file form `PanelPeminjaman`, `PanelLaporan`, dan `JendelaUtama`, memeriksa bahwa kode dapat dikompilasi, dan menyusun README ini. Eksperimen saya jalankan sendiri dan hasilnya berasal dari layar saya.
