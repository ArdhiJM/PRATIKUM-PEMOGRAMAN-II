package inventaris;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.*;

public class AplikasiInventaris {
    private final JFrame frame = new JFrame("Aplikasi Inventaris Barang - Praktikum Pemrograman II");
    private final BarangTableModel tableModel = new BarangTableModel();
    private final JTable tabelBarang = new JTable(tableModel);

    // Komponen Form
    private final JTextField txtKode = new JTextField(15);
    private final JTextField txtNama = new JTextField(15);
    private final JComboBox<String> cmbKategori = new JComboBox<>(new String[]{
        "-- Pilih Kategori --", "Elektronik", "ATK", "Perlengkapan"
    });
    private final JTextField txtJumlah = new JTextField(15);
    private final JTextField txtHarga = new JTextField(15);

    // Label Ringkasan Status
    private final JLabel lblStatus = new JLabel("Siap. Klik baris tabel untuk memilih data ke form.");

    // Menyimpan indeks model baris yang sedang dipilih (-1 jika tidak ada)
    private int barisModelTerpilih = -1;

    public AplikasiInventaris() {
        muatDataAwal(); // Minimal 10 barang dengan 3 kategori (Bagian 2)
        initUI();
    }

    private void muatDataAwal() {
        tableModel.tambahBarang(new Barang("BRG-001", "Laptop Asus Vivobook", "Elektronik", 5, 8500000L));
        tableModel.tambahBarang(new Barang("BRG-002", "Mouse Wireless Logitech", "Elektronik", 25, 175000L));
        tableModel.tambahBarang(new Barang("BRG-003", "Monitor LED 24 Inch", "Elektronik", 8, 1850000L));
        tableModel.tambahBarang(new Barang("BRG-004", "Keyboard Mechanical", "Elektronik", 12, 450000L));
        tableModel.tambahBarang(new Barang("BRG-005", "Kertas A4 80gsm (Rim)", "ATK", 40, 52000L));
        tableModel.tambahBarang(new Barang("BRG-006", "Pulpen Gel Hitam (Box)", "ATK", 30, 24000L));
        tableModel.tambahBarang(new Barang("BRG-007", "Spidol Whiteboard", "ATK", 18, 9500L));
        tableModel.tambahBarang(new Barang("BRG-008", "Buku Tulis Campus (Pak)", "ATK", 15, 38000L));
        tableModel.tambahBarang(new Barang("BRG-009", "Kursi Kerja Ergonomis", "Perlengkapan", 6, 1250000L));
        tableModel.tambahBarang(new Barang("BRG-010", "Rak Arsip Besi 4 Susun", "Perlengkapan", 4, 950000L));
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // --- PANEL ATAS: FORM INPUT & TOMBOL ---
        JPanel panelAtas = new JPanel(new BorderLayout(8, 8));
        panelAtas.setBorder(BorderFactory.createTitledBorder("Form Data Barang"));

        JPanel gridForm = new JPanel(new GridLayout(5, 2, 8, 6));
        gridForm.add(new JLabel("Kode Barang (Unik):"));
        gridForm.add(txtKode);
        gridForm.add(new JLabel("Nama Barang:"));
        gridForm.add(txtNama);
        gridForm.add(new JLabel("Kategori:"));
        gridForm.add(cmbKategori);
        gridForm.add(new JLabel("Jumlah Stok (>= 0):"));
        gridForm.add(txtJumlah);
        gridForm.add(new JLabel("Harga Satuan Rp (>= 0):"));
        gridForm.add(txtHarga);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersihkan = new JButton("Bersihkan");

        btnTambah.addActionListener(e -> prosesTambah());
        btnUbah.addActionListener(e -> prosesUbah());
        btnHapus.addActionListener(e -> prosesHapus());
        btnBersihkan.addActionListener(e -> prosesBersihkan());

        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBersihkan);

        panelAtas.add(gridForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        // --- PANEL TENGAH: JTABLE ---
        tabelBarang.setAutoCreateRowSorter(true);
        tabelBarang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelBarang.setRowHeight(24);

        // Listener pemilihan baris tabel ke form (mengonversi indeks view -> model)
        tabelBarang.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                pilihBarisKeForm();
            }
        });

        JScrollPane scrollTabel = new JScrollPane(tabelBarang);
        scrollTabel.setBorder(BorderFactory.createTitledBorder("Daftar Persediaan Barang"));

        // --- PANEL BAWAH: STATUS BAR ---
        lblStatus.setFont(new Font("SansSerif", Font.ITALIC, 12));
        mainPanel.add(panelAtas, BorderLayout.NORTH);
        mainPanel.add(scrollTabel, BorderLayout.CENTER);
        mainPanel.add(lblStatus, BorderLayout.SOUTH);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(mainPanel);
        frame.setSize(780, 560);
        frame.setLocationRelativeTo(null);
    }

    private Barang bacaDanValidasiForm(int kecualiBarisModel) {
        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        int idxKategori = cmbKategori.getSelectedIndex();
        String teksJumlah = txtJumlah.getText().trim();
        String teksHarga = txtHarga.getText().trim();

        // 1. Validasi Kode Kosong & Duplikat
        if (kode.isEmpty()) {
            tampilkanError("Kode barang wajib diisi!", txtKode);
            return null;
        }
        if (tableModel.isKodeSudahAda(kode, kecualiBarisModel)) {
            tampilkanError("Kode barang '" + kode.toUpperCase() + "' sudah terdaftar! Gunakan kode unik.", txtKode);
            return null;
        }

        // 2. Validasi Nama & Kategori
        if (nama.isEmpty()) {
            tampilkanError("Nama barang wajib diisi!", txtNama);
            return null;
        }
        if (idxKategori <= 0) {
            tampilkanError("Silakan pilih kategori barang!", cmbKategori);
            return null;
        }
        String kategori = (String) cmbKategori.getSelectedItem();

        // 3. Validasi Jumlah (Integer >= 0)
        int jumlah;
        try {
            jumlah = Integer.parseInt(teksJumlah);
            if (jumlah < 0) {
                tampilkanError("Jumlah stok tidak boleh negatif (>= 0)!", txtJumlah);
                return null;
            }
        } catch (NumberFormatException ex) {
            tampilkanError("Jumlah stok harus berupa bilangan bulat angka!", txtJumlah);
            return null;
        }

        // 4. Validasi Harga (Long >= 0) & Overflow Nilai Persediaan
        long harga;
        try {
            harga = Long.parseLong(teksHarga);
            if (harga < 0) {
                tampilkanError("Harga satuan tidak boleh negatif (>= 0)!", txtHarga);
                return null;
            }
            // Uji overflow perkalian jumlah x harga sebelum membuat objek
            Math.multiplyExact((long) jumlah, harga);
        } catch (NumberFormatException ex) {
            tampilkanError("Harga satuan harus berupa angka bulat tanpa titik/koma!", txtHarga);
            return null;
        } catch (ArithmeticException ex) {
            tampilkanError("Nilai persediaan (jumlah x harga) terlalu besar melebihi batas kapasitas!", txtHarga);
            return null;
        }

        return new Barang(kode, nama, kategori, jumlah, harga);
    }

    private void prosesTambah() {
        Barang barangBaru = bacaDanValidasiForm(-1);
        if (barangBaru == null) return;

        tableModel.tambahBarang(barangBaru);
        prosesBersihkan();
        lblStatus.setText("Barang '" + barangBaru.getNama() + "' ditambahkan ke tabel memori.");
    }

    private void prosesUbah() {
        if (barisModelTerpilih < 0) {
            JOptionPane.showMessageDialog(frame, "Pilih baris barang pada tabel terlebih dahulu sebelum mengubah!",
                    "Tidak Ada Baris Terpilih", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Barang barangRevisi = bacaDanValidasiForm(barisModelTerpilih);
        if (barangRevisi == null) return;

        tableModel.ubahBarang(barisModelTerpilih, barangRevisi);
        prosesBersihkan();
        lblStatus.setText("Data barang '" + barangRevisi.getKode() + "' diperbarui.");
    }

    private void prosesHapus() {
        if (barisModelTerpilih < 0) {
            JOptionPane.showMessageDialog(frame, "Pilih baris barang pada tabel terlebih dahulu sebelum menghapus!",
                    "Tidak Ada Baris Terpilih", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Barang target = tableModel.getBarangAt(barisModelTerpilih);
        int konfirmasi = JOptionPane.showConfirmDialog(
                frame,
                "Yakin ingin menghapus barang:\n[" + target.getKode() + "] " + target.getNama() + "?",
                "Konfirmasi Hapus Data",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            tableModel.hapusBarang(barisModelTerpilih);
            prosesBersihkan();
            lblStatus.setText("Barang '" + target.getKode() + "' dihapus dari daftar.");
        }
    }

    private void pilihBarisKeForm() {
        int barisView = tabelBarang.getSelectedRow();
        if (barisView < 0) {
            barisModelTerpilih = -1;
            return;
        }

        // Konversi indeks tampilan (view) ke indeks model asli (penting saat tabel disortir)
        barisModelTerpilih = tabelBarang.convertRowIndexToModel(barisView);
        Barang b = tableModel.getBarangAt(barisModelTerpilih);

        txtKode.setText(b.getKode());
        txtNama.setText(b.getNama());
        cmbKategori.setSelectedItem(b.getKategori());
        txtJumlah.setText(String.valueOf(b.getJumlah()));
        txtHarga.setText(String.valueOf(b.getHarga()));

        lblStatus.setText("Terpilih: [" + b.getKode() + "] " + b.getNama() + " (Indeks Model: " + barisModelTerpilih + ")");
    }

    private void prosesBersihkan() {
        txtKode.setText("");
        txtNama.setText("");
        cmbKategori.setSelectedIndex(0);
        txtJumlah.setText("");
        txtHarga.setText("");
        tabelBarang.clearSelection();
        barisModelTerpilih = -1;
        txtKode.requestFocusInWindow();
        lblStatus.setText("Form dibersihkan. Siap menerima masukan baru.");
    }

    private void tampilkanError(String pesan, JComponent komponen) {
        JOptionPane.showMessageDialog(frame, pesan, "Validasi Input Gagal", JOptionPane.WARNING_MESSAGE);
        komponen.requestFocusInWindow();
        if (komponen instanceof JTextField) {
            ((JTextField) komponen).selectAll();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AplikasiInventaris app = new AplikasiInventaris();
            app.frame.setVisible(true);
        });
    }
}