# P13 - Exception Handling dan Unit Test (SiPerpus)

- Nama: Ariefa Salsabilla Azzahra
- NPM: 2410010519
- Kelas: 5B TI Reg Banjarmasin
- Mata kuliah: Pemrograman Berbasis Objek 2 (TIF1508), Pertemuan 13

## Deskripsi

Proyek ini berisi aturan peminjaman buku (`PeminjamanService`), custom exception `AturanPeminjamanException`, `Validator` untuk isian form, dan unit test JUnit 5 yang memakai DAO di memori (tanpa MySQL).

Latihan mandiri: method `perpanjang(int peminjamanId, LocalDate tanggal)` di `PeminjamanService`. Aturannya:

- perpanjangan menambah 7 hari pada jatuh tempo;
- hanya boleh satu kali (dianggap sudah diperpanjang jika selisih tanggal pinjam dan jatuh tempo lebih dari 7 hari);
- peminjaman yang sudah terlambat atau sudah dikembalikan ditolak;
- setiap pelanggaran melempar `AturanPeminjamanException` dengan pesan yang jelas.

## Hasil Test

Semua test lulus tanpa mengubah file test (29 test bawaan ditambah 4 test `PerpanjanganTest`).

![Panel Test Results: 33 test lulus](screenshots/33-test-lulus.png)

## Catatan Hasil Eksperimen (Praktikum 6)

Setiap eksperimen dijalankan satu per satu, lalu kode dikembalikan seperti semula. Setelah semuanya dikembalikan, hasil test kembali 29 lulus.

**1. `DENDA_PER_HARI` diubah menjadi 2000.**
Hasil: 9 test lulus, 3 test gagal. Test yang gagal adalah yang memeriksa nilai denda: `kembaliTerlambatDikenaiDenda` (harapan 3000, hasil 6000) dan dua kasus `hitungDendaSesuaiHariTerlambat` untuk 1 hari dan 5 hari. Artinya test mengunci tarif denda Rp1.000 per hari, sehingga perubahan tarif yang tidak disengaja langsung ketahuan.

**2. `Math.max(0, hariTerlambat)` diganti menjadi `hariTerlambat`.**
Hasil: 11 test lulus, 1 test gagal, yaitu `hitungDendaSesuaiHariTerlambat` untuk kasus kembali 2 hari sebelum jatuh tempo. Harapannya denda 0, tetapi hasilnya -2000 karena selisih harinya negatif. Artinya `Math.max` diperlukan agar pengembalian lebih awal tidak menghasilkan denda negatif.

**3. Pemeriksaan `sudahKembali()` di `kembalikan` dijadikan komentar.**
Hasil: 11 test lulus, 1 test gagal, yaitu `kembalikanDuaKaliDitolak`. Pengembalian kedua tidak ditolak, jadi `assertThrows` gagal karena tidak ada exception yang dilempar (stok buku juga bisa bertambah dua kali). Artinya pemeriksaan itu mencegah satu peminjaman dikembalikan berulang kali.

**4. Anotasi `@BeforeEach` dihapus dari `PeminjamanServiceTest`.**
Hasil: 4 test lulus, 1 test gagal, 7 test error. Method `siapkanData()` tidak dijalankan, sehingga `bukuDao`, `buku`, dan `anggota` bernilai null dan memunculkan `NullPointerException`. Hanya 4 test `hitungDenda` yang tetap lulus karena memakai method static. Artinya `@BeforeEach` dibutuhkan agar setiap test mulai dari data yang sama.

## Deklarasi Penggunaan AI

Saya memakai Claude (Anthropic) untuk memandu langkah praktikum satu per satu, membantu menulis method `perpanjang` sampai test lulus, dan membantu menyusun README ini. Test saya jalankan sendiri, file test tidak saya ubah, dan hasil eksperimen berasal dari layar saya.
