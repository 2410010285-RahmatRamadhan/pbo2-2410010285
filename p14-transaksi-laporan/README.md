# Pertemuan 12: Integrasi GUI dan Database dengan DAO

## Eksperimen Praktikum 6

**1. Tambah buku, tutup, lalu jalankan lagi.**
Buku yang ditambahkan tetap ada karena tersimpan di tabel `buku` pada MySQL. Pada Pertemuan 10 data hanya disimpan di List dalam memori, sehingga tambahan hilang saat aplikasi ditutup dan yang muncul kembali hanya data contoh.

**2. Hapus buku PBO-001.**
Penghapusan ditolak karena buku tersebut masih dirujuk tabel peminjaman melalui foreign key. MySQL menolak DELETE, JDBC melempar `SQLIntegrityConstraintViolationException`, lalu `BukuDaoJdbc.hapus()` membungkusnya menjadi `DataAksesException` dengan pesan "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman." `BukuController.jalankan()` menangkapnya dan menampilkannya lewat view, disertai detail dari MySQL.

**3. Stop MySQL, lalu klik Cari.**
Muncul pesan "Data buku gagal dibaca." dengan detail "Communications link failure". Aplikasi tidak berhenti karena exception ditangkap di `jalankan()`.

**4. UPDATE judul lewat phpMyAdmin, lalu klik Cari.**
Tabel langsung berubah karena setiap klik Cari menjalankan SELECT baru ke database. Aplikasi tidak menyimpan salinan data (cache) sendiri untuk dipakai ulang.

**5. Kembali ke `BukuDaoMemori.denganContoh()` saat MySQL mati.**
Aplikasi tetap berjalan karena `BukuDaoMemori` tidak membuka koneksi database. Data yang tampil adalah data contoh, dan perubahan hilang saat aplikasi ditutup. Controller dan view tidak perlu diubah karena keduanya hanya mengenal interface `BukuDao`.

## Hasil Unit Test

![Test Results](images/Test-Results.png)

![Test Results](images/Sambungan.png)

## Deklarasi Penggunaan AI

Saya menggunakan Claude (Anthropic) untuk:
- Membantu merapikan jawaban eksperimen Praktikum 6.
- Membantu menyusun README.
