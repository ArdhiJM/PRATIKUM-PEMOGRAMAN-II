# Aplikasi Inventaris Barang — Tugas 3 & Tugas 4 (IF21W0508)

**Identitas Praktikan**
- **Nama:** Ardhi Jamil Muchtar
- **NPM:** 243040002
- **Mata Kuliah:** IF21W0508 - Praktikum Pemrograman II
- **Program Studi / Fakultas:** Teknik Informatika, Fakultas Teknik, Universitas Pasundan
- **Dosen Pengampu:** Wanda Gusdya Purnama, ST., MT.

---

## 1. Struktur Arsip Proyek

Arsip ini menyatukan dua tahap pengembangan aplikasi Inventaris Barang secara terversi agar riwayat perubahan dari Tugas 3 ke Tugas 4 terdokumentasi dengan jelas:

```text
T03_T04_243040002/
├── README.md
├── CHANGELOG.md
├── Laporan_Tugas_03_dan_04_243040002.pdf
├── T03_243040002_v1_InMemory/           # Tugas 3 (v1.0.0) - Penyimpanan di memori & JTable
│   ├── pom.xml
│   └── src/main/java/inventaris/
│       ├── model/Barang.java
│       ├── repo/InMemoryBarangRepository.java
│       └── ui/
│           ├── BarangTableModel.java
│           └── AplikasiInventarisT03.java
└── T04_243040002_v2_JDBC/               # Tugas 4 (v2.0.0) - Persistensi MySQL melalui JDBC
    ├── pom.xml
    ├── .gitignore
    ├── config/db.properties.example
    ├── database/schema_inventaris.sql
    └── src/main/java/inventaris/
        ├── model/Barang.java
        ├── db/DbConfig.java
        ├── dao/
        │   ├── BarangDao.java
        │   └── JdbcBarangDao.java
        ├── service/
        │   ├── DataAccessException.java
        │   └── InventarisService.java
        └── ui/
            ├── BarangTableModel.java
            └── AplikasiInventaris.java
```

---

## 2. Lingkungan Pengembangan (Versi JDK, IDE, & Server Basis Data)

| Komponen | Versi / Perangkat |
| :--- | :--- |
| **JDK** | Java SE 25 LTS (OpenJDK / Eclipse Temurin 25) |
| **IDE** | Eclipse IDE for Java Developers (dengan dukungan Maven / m2e) |
| **Build Tool** | Apache Maven (`pom.xml`, encoding UTF-8) |
| **Server Basis Data** | MySQL Server melalui Laragon (port default `3306`) & HeidiSQL |
| **Driver JDBC** | MySQL Connector/J (`com.mysql:mysql-connector-j:9.1.0`) |

---

## 3. Langkah Build & Run

### A. Menjalankan Tugas 3 (v1.0.0 — In-Memory JTable)
1. Ekstrak arsip ZIP ke folder kerja Anda.
2. Buka **Eclipse IDE**, pilih **File > Import > Maven > Existing Maven Projects**.
3. Pilih folder `T03_243040002_v1_InMemory`, lalu klik **Finish**.
4. Klik kanan berkas `src/main/java/inventaris/ui/AplikasiInventarisT03.java` > **Run As > Java Application**.
5. Aplikasi langsung menampilkan 10 data barang awal lintas 3 kategori (`Elektronik`, `ATK`, `Perlengkapan`) beserta kolom `Nilai Persediaan` dan totalnya.

### B. Menjalankan Tugas 4 (v2.0.0 — Persistensi JDBC MySQL)

#### 1. Persiapan Basis Data di Laragon
1. Jalankan **Laragon** dan klik **Start All** hingga layanan MySQL aktif.
2. Buka **HeidiSQL** (klik tombol **Database** pada Laragon) lalu buka sesi MySQL lokal Anda.
3. Buka dan jalankan berkas `T04_243040002_v2_JDBC/database/schema_inventaris.sql` (`F9`).
4. Pastikan database `inventaris_t04_243040002` dan tabel `barang` terbentuk beserta 10 baris data awal.

#### 2. Impor Proyek di Eclipse
1. Pilih **File > Import > Maven > Existing Maven Projects**.
2. Pilih folder `T04_243040002_v2_JDBC`, lalu klik **Finish**.
3. Jika dependensi belum otomatis terunduh, klik kanan proyek > **Maven > Update Project...** > **OK**.

#### 3. Pengaturan Konfigurasi Koneksi (Di Luar Kode Sumber)
Kredensial basis data **tidak disimpan di dalam kode sumber**. Atur tiga *environment variable* pada Eclipse melalui **Run As > Run Configurations... > Java Application > AplikasiInventaris > tab Environment**:

| Name | Contoh Value (Laragon Lokal) | Keterangan |
| :--- | :--- | :--- |
| `PP2_DB_URL` | `jdbc:mysql://localhost:3306/inventaris_t04_243040002` | Sesuaikan port jika Laragon tidak memakai `3306` |
| `PP2_DB_USER` | `root` | Akun MySQL dengan izin `SELECT, INSERT, UPDATE, DELETE` |
| `PP2_DB_PASSWORD` | *(kosongkan jika bawaan Laragon)* | Wajib didaftarkan meski kosong; tidak di-trim |

> **Alternatif tanpa environment variable:** Salin berkas `config/db.properties.example` menjadi `config/db.properties` di dalam direktori root proyek `T04_243040002_v2_JDBC` lalu isi nilainya. Berkas `config/db.properties` sudah didaftarkan di `.gitignore` agar tidak ikut terkumpul bersama kode sumber.

#### 4. Build & Run via Terminal Maven (Opsional)
```bash
cd T04_243040002_v2_JDBC
mvn clean compile
```

---

## 4. Ringkasan Pengujian yang Didukung

### Tugas 3 (v1.0.0)
- Dataset awal 10 barang pada 3 kategori (`Elektronik`, `ATK`, `Perlengkapan`).
- Operasi Tambah, Pilih Baris ke Form, Ubah, Hapus (dengan dialog konfirmasi), dan Bersihkan.
- Penolakan kode kosong/duplikat, angka negatif/non-angka, serta aksi Ubah/Hapus tanpa baris terpilih.
- Pembaruan otomatis kolom `Nilai Persediaan` (`jumlah x harga`) dan total persediaan.

### Tugas 4 (v2.0.0)
- Persistensi data penuh pada MySQL (tutup dan buka ulang aplikasi tetap menampilkan perubahan terakhir).
- Operasi CRUD (`SELECT`, `INSERT`, `UPDATE`, `DELETE`) dan pencarian `kode`/`nama` menggunakan `PreparedStatement`.
- Penyegaran (`refresh`) `JTable` langsung dari basis data setelah operasi berhasil.
- Penanganan teks berisi apostrof (mis. `Buku O'Reilly Java` atau `Pulpen Jumbo's`) serta *escaping* karakter wildcard `LIKE` (`%`, `_`).
- Pengelolaan `Connection`, `PreparedStatement`, dan `ResultSet` menggunakan `try-with-resources`.
- Penanganan kegagalan koneksi/autentikasi/duplikat tanpa menampilkan pesan berhasil atau mengubah isi tabel secara semu.
