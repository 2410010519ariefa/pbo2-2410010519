package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import java.time.LocalDate;
import java.util.List;

/** Kontrak query laporan. */
public interface LaporanDao {

    /** Peminjaman yang belum dikembalikan, diurutkan dari jatuh tempo terdekat. */
    List<BarisLaporan> peminjamanAktif();

    /** Daftar peminjaman pada rentang tanggal pinjam, disaring menurut status. */
    List<BarisLaporan> peminjaman(LocalDate dari, LocalDate sampai,
                                  StatusPeminjaman status, LocalDate acuan);

    /** Jumlah peminjaman dan total denda setiap buku pada rentang tanggal pinjam. */
    List<RekapBuku> rekapBuku(LocalDate dari, LocalDate sampai);
}