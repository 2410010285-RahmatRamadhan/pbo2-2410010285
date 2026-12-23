package id.ac.uniska.pbo2.siperpus.model;

/** Rekap jumlah peminjaman dan total denda per buku (hasil GROUP BY). */
public record RekapBuku(String kode, String judul, int jumlahPinjam, long totalDenda) {
}
