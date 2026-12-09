# Praktikum Pemrograman II - Modul 10 (JTable & TableModel)

- **Mata Kuliah:** IF21W0508 - Praktikum Pemrograman II
- **Dosen Pengampu:** Wanda Gusdya Purnama, ST., MT.
- **Nama / NPM:** Ardhi Jamil Muhctar / `243040002`
- **Kelas:** B
- **Proyek / Package:** `T03_243040002` (`package p10`)

---

## Deskripsi Singkat

Proyek ini merupakan implementasi latihan dan eksperimen **Modul 10** mengenai pemisahan data model (`DefaultTableModel`) dengan komponen tampilan tabel (`JTable`) pada Java Swing. Program ini mendemonstrasikan:
1. Pembungkusan `JTable` menggunakan `JScrollPane` agar *header* kolom tampil dan tabel mendukung pengguliran (*scrolling*).
2. Pengaturan kolom agar bersifat hanya-baca (*read-only*) melalui `isCellEditable()`.
3. Pendefinisian tipe data kolom secara eksplisit menggunakan `getColumnClass()` agar fitur *sorting* kolom numerik (`ID` dan `Stok`) berjalan secara matematis (`3, 20, 100`), bukan alfabetis.
4. Konversi indeks baris tampilan (*view index*) ke indeks data asli (*model index*) menggunakan `convertRowIndexToModel()` setelah tabel diurutkan.
5. Eksekusi antarmuka grafis secara aman (*thread-safe*) melalui *Event Dispatch Thread* (EDT).

---

## Spesifikasi Lingkungan Pengembangan

- **Versi JDK:** Java SE 25 (`javac 25.0.3`) / kompatibel dengan JDK 17+
- **Pustaka GUI:** Java Swing (`javax.swing.*`) & AWT (`java.awt.*`)
- **IDE:** Apache NetBeans IDE 28 / Visual Studio Code

---

## Struktur Proyek

```text
T03_243040002/
├── src/
│   └── p10/
│       └── Main.java       # Kelas utama aplikasi GUI JTable & TableModel
├── pom.xml                 # Konfigurasi proyek Maven (jika menggunakan NetBeans Maven)
└── README.md               # Dokumentasi proyek praktikum Modul 10
```

---

## Langkah Kompilasi dan Eksekusi

### A. Melalui Terminal / Command Prompt
1. Buka terminal dan arahkan ke direktori utama proyek (`pp2-p10-243040002`):
   ```bash
   cd pp2-p10-243040002
   ```
2. Kompilasi berkas sumber Java ke folder `bin` (atau `target/classes`):
   ```bash
   javac -d bin src/p10/Main.java
   ```
3. Jalankan program utama:
   ```bash
   java -cp bin p10.Main
   ```

### B. Melalui IDE (Apache NetBeans / VS Code)
1. Buka proyek `pp2-p10-243040002` di IDE.
2. Buka berkas `src/p10/Main.java`.
3. Tekan **Shift + F6** (NetBeans) atau klik tombol **Run** pada metode `main` di VS Code.

---

## Ringkasan Skenario Pengujian

| Kasus Uji | Langkah Pengujian | Hasil yang Diharapkan |
| :--- | :--- | :--- |
| **Sorting Stok Numerik** | Klik *header* kolom **Stok** | Baris terurut secara numerik: `3` (Penghapus), `20` (Pensil), `100` (Buku). |
| **Pemilihan Baris Pasca-Sorting** | Pilih baris teratas (**Penghapus**) lalu klik **Lihat ID** | Dialog menampilkan `3` sesuai data model berkat `convertRowIndexToModel()`. |
| **Tanpa Pilihan Baris** | Klik tombol **Lihat ID** saat belum ada baris yang dipilih | Program tidak memproses indeks `-1` dan tidak terjadi *exception*. |
| **Proteksi Edit Sel Langsung** | Klik dua kali pada salah satu sel di dalam tabel | Sel tidak dapat diedit secara langsung (`isCellEditable` = `false`). |