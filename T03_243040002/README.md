# Tugas 3 Praktikum Pemrograman II - Aplikasi Inventaris Barang

- **Mata Kuliah:** IF21W0508 - Praktikum Pemrograman II
- **NIM / Nama:** [NIM Anda] - [Nama Anda]

## Spesifikasi Lingkungan
- **JDK Version:** Java SE 17 / 21 LTS
- **GUI Framework:** Java Swing (`javax.swing.*`) & AWT (`java.awt.*`)
- **IDE:** Apache NetBeans / Eclipse / IntelliJ IDEA

## Struktur Direktori
- `src/inventaris/Barang.java` : Kelas model domain barang dan perhitungan nilai persediaan.
- `src/inventaris/BarangTableModel.java` : Custom `AbstractTableModel` untuk sinkronisasi koleksi ke `JTable`.
- `src/inventaris/AplikasiInventaris.java` : Kelas utama GUI, validasi masukan, dan penanganan event tabel.

## Langkah Build & Run (Terminal)
1. Masuk ke direktori utama proyek:
   ```bash
   cd T03_[NIM]