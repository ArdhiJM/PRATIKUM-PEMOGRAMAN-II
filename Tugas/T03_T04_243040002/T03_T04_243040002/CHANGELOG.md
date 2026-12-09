# Catatan Perubahan (Changelog) — Aplikasi Inventaris Barang

## [2.0.0] — Tugas 4 (Persistensi Basis Data Melalui JDBC)
### Ditambahkan
- Skema basis data relasional MySQL `inventaris_t04_243040002` dan tabel `barang` (`PRIMARY KEY kode`, `CHECK (jumlah >= 0)`, `CHECK (harga >= 0)`).
- Dependensi `com.mysql:mysql-connector-j:9.1.0` pada `pom.xml`.
- Paket `inventaris.db` (`DbConfig.java`) untuk membaca konfigurasi koneksi dari *environment variable* (`PP2_DB_URL`, `PP2_DB_USER`, `PP2_DB_PASSWORD`) atau berkas eksternal `config/db.properties`.
- Paket `inventaris.dao` (`BarangDao.java` dan `JdbcBarangDao.java`) dengan `PreparedStatement` dan `try-with-resources` untuk operasi `findAll`, `searchByKodeOrNama`, `existsByKode`, `insert`, `update`, dan `deleteByKode`.
- Paket `inventaris.service` (`InventarisService.java` dan `DataAccessException.java`) untuk validasi bisnis dan penerjemahan `SQLException` (`SQLState` 08xxx, 28000, 23000, 42S02).
- Panel pencarian basis data berdasarkan `kode` atau `nama` (`txtCari`, tombol `Cari`, tombol `Tampilkan Semua`) yang aman terhadap tanda apostrof dan karakter wildcard SQL.
- Eksekusi operasi JDBC di latar belakang menggunakan `SwingWorker` agar antarmuka Swing tetap responsif dan pembaruan `JTable` berlangsung aman di EDT.

### Diubah
- Penyimpanan utama yang sebelumnya berada di memori (`InMemoryBarangRepository`) digantikan oleh lapisan DAO JDBC ke MySQL.
- Setiap operasi CRUD hanya memperbarui `JTable` setelah kueri ke basis data benar-benar berhasil dan data dimuat ulang dari server.

### Dipertahankan
- Struktur domain `Barang` (`kode`, `nama`, `kategori`, `jumlah`, `harga`, `getNilaiPersediaan()`).
- Struktur `BarangTableModel` dan pemformatan mata uang Rupiah pada `JTable`.
- Dataset awal 10 barang pada 3 kategori (`Elektronik`, `ATK`, `Perlengkapan`).

---

## [1.0.0] — Tugas 3 (Input Data dan JTable)
### Ditambahkan
- Aplikasi desktop Java Swing `AplikasiInventarisT03` dengan form input dan `JTable`.
- Model `Barang` dengan validasi atribut dan perhitungan `nilaiPersediaan = jumlah * harga`.
- Penyimpanan sementara di memori melalui `InMemoryBarangRepository` berisi 10 data barang awal dalam 3 kategori.
- Fitur Tambah, Pilih baris ke form, Ubah, Hapus dengan konfirmasi, Bersihkan, serta validasi kode kosong/duplikat, angka negatif/non-angka, dan aksi tanpa baris terpilih.
