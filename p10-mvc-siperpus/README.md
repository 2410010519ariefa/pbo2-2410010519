# p10-mvc-siperpus

Praktikum 10 - Class Diagram dan MVC (SiPerpus: Data Buku)

## Jawaban Eksperimen Praktikum 6

- Eksperimen 1: Saat BukuDaoMemori.denganContoh() diganti new BukuDaoMemori(), tabel tampil kosong dan status menampilkan "Menampilkan 0 buku". Hanya kelas AplikasiBuku yang perlu diubah, karena controller dan view hanya mengenal interface BukuDao.

- Eksperimen 2: Saat menambah buku berkode PBO-001, muncul pesan kesalahan bahwa kode sudah dipakai buku lain. Setelah pesan ditutup, dialog muncul lagi dengan isian sebelumnya masih terisi, jadi pengguna tidak perlu mengetik ulang.

- Eksperimen 3: PanelBuku harus mengimpor BukuDao. Ini melanggar pola MVC karena view jadi mengakses data langsung. Tugas view hanya menampilkan data dan meneruskan aksi, sedangkan akses data adalah tugas controller melalui DAO.

- Eksperimen 4: BukuDaoMemori langsung gagal dikompilasi, karena kelas yang implements BukuDao wajib mengimplementasikan semua method interface, termasuk stokHabis() yang baru.

- Eksperimen 5: Kelas yang diubah adalah BukuController, karena listener tombol dipasang di controller. PanelBuku tidak diubah karena view hanya menyusun tampilan dan tidak boleh berisi logika aplikasi.

## Deklarasi Penggunaan AI

Saya menggunakan Claude (Anthropic) untuk memandu langkah pengerjaan praktikum, yaitu penamaan komponen di GUI Builder dan penempatan kode di NetBeans. Jawaban eksperimen dan README saya periksa sendiri.
