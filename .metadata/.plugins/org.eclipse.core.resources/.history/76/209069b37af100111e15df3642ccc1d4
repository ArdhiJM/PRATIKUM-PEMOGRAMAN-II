package inventaris.ui;

import inventaris.model.Barang;
import inventaris.repo.InMemoryBarangRepository;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;

public class AplikasiInventarisT03 extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final String[] DAFTAR_KATEGORI = {"Elektronik", "ATK", "Perlengkapan"};

    private final InMemoryBarangRepository repository;
    private final BarangTableModel tableModel;

    private JTextField txtKode;
    private JTextField txtNama;
    private JComboBox<String> cmbKategori;
    private JTextField txtJumlah;
    private JTextField txtHarga;

    private JButton btnTambah;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnBersihkan;

    private JTable tabelBarang;
    private JLabel lblStatus;

    private int barisModelTerpilih = -1;

    public AplikasiInventarisT03(InMemoryBarangRepository repository) {
        this.repository = repository;
        this.tableModel = new BarangTableModel();
        inisialisasiKomponen();
        segarkanTabel();
    }

    private void inisialisasiKomponen() {
        setTitle("Aplikasi Inventaris Barang v1.0 (Tugas 3 - In-Memory JTable)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 560);
        setLocationRelativeTo(null);

        JPanel panelUtama = new JPanel(new BorderLayout(10, 10));
        panelUtama.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // --- PANEL FORM INPUT ---
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Form Input Data Barang"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtKode = new JTextField(15);
        txtNama = new JTextField(22);
        cmbKategori = new JComboBox<>(DAFTAR_KATEGORI);
        txtJumlah = new JTextField(10);
        txtHarga = new JTextField(14);

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panelForm.add(new JLabel("Kode Barang:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.4;
        panelForm.add(txtKode, gbc);

        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0;
        panelForm.add(new JLabel("Kategori:"), gbc);
        gbc.gridx = 3; gbc.gridy = 0; gbc.weightx = 0.4;
        panelForm.add(cmbKategori, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panelForm.add(new JLabel("Nama Barang:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 3; gbc.weightx = 1.0;
        panelForm.add(txtNama, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panelForm.add(new JLabel("Jumlah Stok:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.4;
        panelForm.add(txtJumlah, gbc);

        gbc.gridx = 2; gbc.gridy = 2; gbc.weightx = 0;
        panelForm.add(new JLabel("Harga Satuan (Rp):"), gbc);
        gbc.gridx = 3; gbc.gridy = 2; gbc.weightx = 0.4;
        panelForm.add(txtHarga, gbc);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 2));
        btnTambah = new JButton("Tambah");
        btnUbah = new JButton("Ubah");
        btnHapus = new JButton("Hapus");
        btnBersihkan = new JButton("Bersihkan");

        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBersihkan);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 4;
        panelForm.add(panelTombol, gbc);

        panelUtama.add(panelForm, BorderLayout.NORTH);

        // --- TABEL INVENTARIS ---
        tabelBarang = new JTable(tableModel);
        tabelBarang.setAutoCreateRowSorter(true);
        tabelBarang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelBarang.setRowHeight(24);
        aturRendererKolomTabel();

        panelUtama.add(new JScrollPane(tabelBarang), BorderLayout.CENTER);

        // --- STATUS BAR ---
        lblStatus = new JLabel("Mode In-Memory siap digunakan.");
        lblStatus.setBorder(BorderFactory.createEmptyBorder(4, 2, 0, 2));
        panelUtama.add(lblStatus, BorderLayout.SOUTH);

        setContentPane(panelUtama);
        pasangListener();
    }

    private void aturRendererKolomTabel() {
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        formatRupiah.setMaximumFractionDigits(0);

        DefaultTableCellRenderer rendererRupiah = new DefaultTableCellRenderer() {
            private static final long serialVersionUID = 1L;

            @Override
            protected void setValue(Object value) {
                if (value instanceof Number) {
                    setText(formatRupiah.format(((Number) value).longValue()));
                } else {
                    super.setValue(value);
                }
            }
        };
        rendererRupiah.setHorizontalAlignment(SwingConstants.RIGHT);

        DefaultTableCellRenderer rendererKanan = new DefaultTableCellRenderer();
        rendererKanan.setHorizontalAlignment(SwingConstants.RIGHT);

        tabelBarang.getColumnModel().getColumn(3).setCellRenderer(rendererKanan);
        tabelBarang.getColumnModel().getColumn(4).setCellRenderer(rendererRupiah);
        tabelBarang.getColumnModel().getColumn(5).setCellRenderer(rendererRupiah);
    }

    private void pasangListener() {
        tabelBarang.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int barisView = tabelBarang.getSelectedRow();
                if (barisView < 0) {
                    barisModelTerpilih = -1;
                    return;
                }
                barisModelTerpilih = tabelBarang.convertRowIndexToModel(barisView);
                Barang b = tableModel.getBarangAt(barisModelTerpilih);
                txtKode.setText(b.getKode());
                txtKode.setEditable(false);
                txtNama.setText(b.getNama());
                cmbKategori.setSelectedItem(b.getKategori());
                txtJumlah.setText(String.valueOf(b.getJumlah()));
                txtHarga.setText(String.valueOf(b.getHarga()));
            }
        });

        btnTambah.addActionListener(e -> aksiTambah());
        btnUbah.addActionListener(e -> aksiUbah());
        btnHapus.addActionListener(e -> aksiHapus());
        btnBersihkan.addActionListener(e -> bersihkanForm());
    }

    private Barang bacaDanValidasiInput() {
        String kode = txtKode.getText();
        String nama = txtNama.getText();
        String kategori = (String) cmbKategori.getSelectedItem();

        if (kode == null || kode.trim().isEmpty()) {
            txtKode.requestFocus();
            throw new IllegalArgumentException("Kode barang tidak boleh kosong.");
        }
        if (nama == null || nama.trim().isEmpty()) {
            txtNama.requestFocus();
            throw new IllegalArgumentException("Nama barang tidak boleh kosong.");
        }

        int jumlah;
        try {
            jumlah = Integer.parseInt(txtJumlah.getText().trim());
        } catch (NumberFormatException ex) {
            txtJumlah.requestFocus();
            throw new IllegalArgumentException("Jumlah stok harus berupa bilangan bulat valid.");
        }

        long harga;
        try {
            harga = Long.parseLong(txtHarga.getText().trim());
        } catch (NumberFormatException ex) {
            txtHarga.requestFocus();
            throw new IllegalArgumentException("Harga satuan harus berupa angka bulat valid.");
        }

        Barang barang = new Barang(kode, nama, kategori, jumlah, harga);
        barang.getNilaiPersediaan();
        return barang;
    }

    private void aksiTambah() {
        try {
            Barang barangBaru = bacaDanValidasiInput();
            repository.tambah(barangBaru);
            segarkanTabel();
            bersihkanForm();
            JOptionPane.showMessageDialog(
                    this,
                    "Data barang '" + barangBaru.getKode() + "' berhasil ditambahkan.",
                    "Tambah Berhasil",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (ArithmeticException ex) {
            tampilkanPeringatan("Nilai persediaan (jumlah x harga) terlalu besar.");
        } catch (IllegalArgumentException ex) {
            tampilkanPeringatan(ex.getMessage());
        }
    }

    private void aksiUbah() {
        if (barisModelTerpilih < 0) {
            tampilkanPeringatan("Pilih baris barang pada tabel terlebih dahulu sebelum mengubah data.");
            return;
        }
        try {
            Barang barangUbah = bacaDanValidasiInput();
            repository.ubah(barangUbah);
            segarkanTabel();
            bersihkanForm();
            JOptionPane.showMessageDialog(
                    this,
                    "Data barang '" + barangUbah.getKode() + "' berhasil diperbarui.",
                    "Ubah Berhasil",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (ArithmeticException ex) {
            tampilkanPeringatan("Nilai persediaan (jumlah x harga) terlalu besar.");
        } catch (IllegalArgumentException ex) {
            tampilkanPeringatan(ex.getMessage());
        }
    }

    private void aksiHapus() {
        if (barisModelTerpilih < 0) {
            tampilkanPeringatan("Pilih baris barang pada tabel terlebih dahulu sebelum menghapus data.");
            return;
        }

        Barang target = tableModel.getBarangAt(barisModelTerpilih);
        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus barang '" + target.getNama() + "' (Kode: " + target.getKode() + ")?",
                "Konfirmasi Hapus Data",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        repository.hapus(target.getKode());
        segarkanTabel();
        bersihkanForm();
        JOptionPane.showMessageDialog(
                this,
                "Data barang '" + target.getKode() + "' berhasil dihapus.",
                "Hapus Berhasil",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void segarkanTabel() {
        List<Barang> daftar = repository.ambilSemua();
        tableModel.setData(daftar);

        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        formatRupiah.setMaximumFractionDigits(0);
        long totalNilai = tableModel.hitungTotalNilaiPersediaan();

        lblStatus.setForeground(new Color(22, 101, 52));
        lblStatus.setText("Penyimpanan Memori (v1.0) | Jumlah Item: " + daftar.size()
                + " barang | Total Nilai Persediaan: " + formatRupiah.format(totalNilai));
    }

    private void bersihkanForm() {
        txtKode.setText("");
        txtKode.setEditable(true);
        txtNama.setText("");
        cmbKategori.setSelectedIndex(0);
        txtJumlah.setText("");
        txtHarga.setText("");
        barisModelTerpilih = -1;
        tabelBarang.clearSelection();
        txtKode.requestFocus();
    }

    private void tampilkanPeringatan(String pesan) {
        lblStatus.setForeground(new Color(180, 83, 9));
        lblStatus.setText("Validasi ditolak: " + pesan);
        JOptionPane.showMessageDialog(this, pesan, "Peringatan Validasi", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AplikasiInventarisT03 app = new AplikasiInventarisT03(new InMemoryBarangRepository());
            app.setVisible(true);
        });
    }
}
