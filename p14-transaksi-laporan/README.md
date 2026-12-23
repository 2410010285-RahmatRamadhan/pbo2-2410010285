# Pertemuan 14: Transaksi, Laporan, dan Uji Kegunaan (`p14-transaksi-laporan`)

## Hasil Unit Test

![Test Results](images/Test-Results.png)

![Test Results](images/Sambungan.png)

Catatan: Pada pengujian Maven Surefire terakhir tercatat **43 test lulus** (0 gagal, 0 error, 0 dilewati), lebih banyak dari angka rujukan modul (39 test) karena `FormatTest` yang disertakan memuat 7 kasus uji.

## Eksperimen Praktikum 6 (Halaman Peminjaman & Jendela Utama)

1. **Mengubah `IS NULL` menjadi `IS NOT NULL` pada `LaporanDaoJdbc.peminjamanAktif()`**  
   Daftar yang tampil pada halaman Peminjaman berubah menjadi peminjaman yang **sudah dikembalikan**, bukan transaksi yang masih aktif. Setelah pengujian, query dikembalikan ke `IS NULL`.

2. **Meminjamkan buku kepada anggota yang sama sampai empat kali**  
   Peminjaman ke-4 ditolak dengan pesan peringatan bahwa batas pinjam aktif sudah tercapai (maksimal 3 buku). Aturan dan exception (`AturanPeminjamanException`) dihasilkan oleh `PeminjamanService`, lalu ditampilkan sebagai peringatan oleh `PeminjamanController`.

3. **Mengembalikan buku lewat jatuh tempo lalu membuka tab Buku**  
   Stok di tab Buku langsung berubah tanpa menekan tombol refresh karena `JendelaUtama` memasang `ChangeListener` (`halamanTabStateChanged`) yang memicu callback pemuatan ulang data setiap kali tab dibuka.

## Eksperimen Tugas 2 (Halaman Laporan, Ekspor CSV, dan Cetak)

1. **Filter `01/09/2026` sampai `30/09/2026` dengan status `Terlambat`**  
   Hasilnya dapat berbeda jika dicoba pada hari lain karena penentuan status terlambat untuk transaksi yang belum kembali memakai tanggal acuan (`LocalDate.now()`, yaitu `jatuh_tempo < acuan`).

2. **Ekspor CSV lalu dibuka di Excel**  
   Kolom denda dapat dijumlahkan dengan rumus `SUM` selama nilai yang diekspor berupa angka mentah (misalnya `3000` atau `0`), bukan string berformat `Rp...`, dengan pemisah titik koma (`;`) dan UTF-8 BOM.

3. **Cetak dengan `Microsoft Print to PDF`**  
   Hasil cetak melalui `JTable.print` menyertakan judul laporan yang dikirim dari `LaporanController` serta penomoran halaman (`Halaman {0}`).

## Deklarasi Penggunaan AI

AI digunakan sebagai asisten teknis untuk menyusun/merapikan struktur kode proyek, memperbaiki penyesuaian antar-kelas (`AnggotaController` dan pemanggilan refresh di `AplikasiSiPerpus`), serta merangkum jawaban eksperimen dan dokumentasi `README.md`. Verifikasi kompilasi, unit test, dan tangkapan layar dilakukan secara manual di lingkungan lokal.
