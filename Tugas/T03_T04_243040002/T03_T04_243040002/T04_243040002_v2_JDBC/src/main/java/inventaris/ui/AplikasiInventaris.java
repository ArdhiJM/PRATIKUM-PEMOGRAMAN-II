package inventaris.ui;

import inventaris.dao.JdbcBarangDao;
import inventaris.model.Barang;
import inventaris.service.DataAccessException;
import inventaris.service.InventarisService;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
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
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableCellRenderer;

public class AplikasiInventaris extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final String[] DAFTAR_KATEGORI = {"Elektronik", "ATK", "Perlengkapan"};

    private final InventarisService service;
    private final BarangTableModel tableModel;

    private JTextField txtKode;
    private JTextField txtNama;
    private JComboBox<String> cmbKategori;
    private JTextField txtJumlah;
    private JTextField txtHarga;
    private JTextField txtCari;

    private JButton btnTambah;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnBersihkan;
    private JButton btnCari;
    private JButton btnResetCari;

    private JTable tabelBarang;
    private JLabel lblStatus;

    private int barisModelTerpilih = -1;

    public AplikasiInventaris(InventarisService service) {
        this.service = service;
        this.tableModel = new BarangTableModel();
        inisialisasiKomponen();
        muatDataDariDatabase("");
    }

    private void inisialisasiKomponen() {
        setTitle("Aplikasi Inventaris Barang v2.0 (Tugas 4 - Persistensi JDBC)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(960, 620);
        setLocationRelativeTo(null);

        JPanel panelUtama = new JPanel(new BorderLayout(10, 10));
        panelUtama.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // --- PANEL FORM INPUT (NORTH) ---
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Form Data Barang"));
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

        JPanel panelTombolCrud = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 2));
        btnTambah = new JButton("Tambah");
        btnUbah = new JButton("Ubah");
        btnHapus = new JButton("Hapus");
        btnBersihkan = new JButton("Bersihkan");

        panelTombolCrud.add(btnTambah);
        panelTombolCrud.add(btnUbah);
        panelTombolCrud.add(btnHapus);
        panelTombolCrud.add(btnBersihkan);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 4;
        panelForm.add(panelTombolCrud, gbc);

        panelUtama.add(panelForm, BorderLayout.NORTH);

        // --- PANEL TENGAH: PENCARIAN + JTABLE ---
        JPanel panelTengah = new JPanel(new BorderLayout(6, 6));

        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        panelCari.setBorder(BorderFactory.createTitledBorder("Pencarian Basis Data"));
        txtCari = new JTextField(26);
        btnCari = new JButton("Cari (Kode / Nama)");
        btnResetCari = new JButton("Tampilkan Semua");

        panelCari.add(new JLabel("Kata Kunci:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);
        panelCari.add(btnResetCari);
        panelTengah.add(panelCari, BorderLayout.NORTH);

        tabelBarang = new JTable(tableModel);
        tabelBarang.setAutoCreateRowSorter(true);
        tabelBarang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelBarang.setRowHeight(24);
        aturRendererKolomTabel();

        panelTengah.add(new JScrollPane(tabelBarang), BorderLayout.CENTER);
        panelUtama.add(panelTengah, BorderLayout.CENTER);

        // --- STATUS BAR ---
        lblStatus = new JLabel("Menghubungkan ke basis data...");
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
        btnCari.addActionListener(e -> muatDataDariDatabase(txtCari.getText()));
        txtCari.addActionListener(e -> muatDataDariDatabase(txtCari.getText()));
        btnResetCari.addActionListener(e -> {
            txtCari.setText("");
            muatDataDariDatabase("");
        });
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
        final Barang barangBaru;
        try {
            barangBaru = bacaDanValidasiInput();
        } catch (ArithmeticException ex) {
            tampilkanPeringatan("Nilai persediaan (jumlah x harga) terlalu besar (overflow).");
            return;
        } catch (IllegalArgumentException ex) {
            tampilkanPeringatan(ex.getMessage());
            return;
        }

        setKontrolAktif(false);
        lblStatus.setForeground(Color.DARK_GRAY);
        lblStatus.setText("Menyimpan data barang ke basis data...");
        final String kataKunci = txtCari.getText();

        new SwingWorker<List<Barang>, Void>() {
            @Override
            protected List<Barang> doInBackground() throws Exception {
                service.tambahBarang(barangBaru);
                return service.cariBarang(kataKunci);
            }

            @Override
            protected void done() {
                setKontrolAktif(true);
                try {
                    List<Barang> daftarTerbaru = get();
                    tableModel.setData(daftarTerbaru);
                    bersihkanForm();
                    perbaruiStatusSukses(daftarTerbaru);
                    JOptionPane.showMessageDialog(
                            AplikasiInventaris.this,
                            "Data barang '" + barangBaru.getKode() + "' berhasil disimpan ke basis data.",
                            "Simpan Berhasil",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException ex) {
                    tanganiKegagalanEksekusi(ex.getCause());
                }
            }
        }.execute();
    }

    private void aksiUbah() {
        if (barisModelTerpilih < 0) {
            tampilkanPeringatan("Pilih baris barang pada tabel terlebih dahulu sebelum mengubah data.");
            return;
        }

        final Barang barangUbah;
        try {
            barangUbah = bacaDanValidasiInput();
        } catch (ArithmeticException ex) {
            tampilkanPeringatan("Nilai persediaan (jumlah x harga) terlalu besar (overflow).");
            return;
        } catch (IllegalArgumentException ex) {
            tampilkanPeringatan(ex.getMessage());
            return;
        }

        setKontrolAktif(false);
        lblStatus.setForeground(Color.DARK_GRAY);
        lblStatus.setText("Memperbarui data barang di basis data...");
        final String kataKunci = txtCari.getText();

        new SwingWorker<List<Barang>, Void>() {
            @Override
            protected List<Barang> doInBackground() throws Exception {
                service.ubahBarang(barangUbah);
                return service.cariBarang(kataKunci);
            }

            @Override
            protected void done() {
                setKontrolAktif(true);
                try {
                    List<Barang> daftarTerbaru = get();
                    tableModel.setData(daftarTerbaru);
                    bersihkanForm();
                    perbaruiStatusSukses(daftarTerbaru);
                    JOptionPane.showMessageDialog(
                            AplikasiInventaris.this,
                            "Data barang '" + barangUbah.getKode() + "' berhasil diperbarui.",
                            "Pembaruan Berhasil",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException ex) {
                    tanganiKegagalanEksekusi(ex.getCause());
                }
            }
        }.execute();
    }

    private void aksiHapus() {
        if (barisModelTerpilih < 0) {
            tampilkanPeringatan("Pilih baris barang pada tabel terlebih dahulu sebelum menghapus data.");
            return;
        }

        Barang target = tableModel.getBarangAt(barisModelTerpilih);
        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus barang '" + target.getNama() + "' (Kode: " + target.getKode() + ") dari basis data?",
                "Konfirmasi Hapus Data",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        final String kodeHapus = target.getKode();
        setKontrolAktif(false);
        lblStatus.setForeground(Color.DARK_GRAY);
        lblStatus.setText("Menghapus data barang dari basis data...");
        final String kataKunci = txtCari.getText();

        new SwingWorker<List<Barang>, Void>() {
            @Override
            protected List<Barang> doInBackground() throws Exception {
                service.hapusBarang(kodeHapus);
                return service.cariBarang(kataKunci);
            }

            @Override
            protected void done() {
                setKontrolAktif(true);
                try {
                    List<Barang> daftarTerbaru = get();
                    tableModel.setData(daftarTerbaru);
                    bersihkanForm();
                    perbaruiStatusSukses(daftarTerbaru);
                    JOptionPane.showMessageDialog(
                            AplikasiInventaris.this,
                            "Data barang '" + kodeHapus + "' berhasil dihapus dari basis data.",
                            "Penghapusan Berhasil",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException ex) {
                    tanganiKegagalanEksekusi(ex.getCause());
                }
            }
        }.execute();
    }

    private void muatDataDariDatabase(String kataKunci) {
        setKontrolAktif(false);
        lblStatus.setForeground(Color.DARK_GRAY);
        lblStatus.setText("Memuat data dari basis data...");

        new SwingWorker<List<Barang>, Void>() {
            @Override
            protected List<Barang> doInBackground() throws Exception {
                return service.cariBarang(kataKunci);
            }

            @Override
            protected void done() {
                setKontrolAktif(true);
                try {
                    List<Barang> hasil = get();
                    tableModel.setData(hasil);
                    bersihkanForm();
                    perbaruiStatusSukses(hasil);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException ex) {
                    tanganiKegagalanEksekusi(ex.getCause());
                }
            }
        }.execute();
    }

    private void perbaruiStatusSukses(List<Barang> daftar) {
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        formatRupiah.setMaximumFractionDigits(0);
        long totalNilai = tableModel.hitungTotalNilaiPersediaan();

        lblStatus.setForeground(new Color(22, 101, 52));
        lblStatus.setText("Terhubung ke MySQL | Menampilkan " + daftar.size()
                + " barang | Total Nilai Persediaan: " + formatRupiah.format(totalNilai));
    }

    private void tanganiKegagalanEksekusi(Throwable penyebab) {
        if (penyebab instanceof IllegalArgumentException) {
            lblStatus.setForeground(new Color(180, 83, 9));
            lblStatus.setText("Validasi ditolak: " + penyebab.getMessage());
            tampilkanPeringatan(penyebab.getMessage());
        } else if (penyebab instanceof DataAccessException) {
            lblStatus.setForeground(Color.RED);
            lblStatus.setText("Kegagalan basis data: operasi dibatalkan (tabel tidak diubah).");
            JOptionPane.showMessageDialog(
                    this,
                    penyebab.getMessage(),
                    "Kesalahan Basis Data",
                    JOptionPane.ERROR_MESSAGE);
        } else {
            String pesan = (penyebab != null && penyebab.getMessage() != null)
                    ? penyebab.getMessage()
                    : "Terjadi kesalahan tidak terduga saat mengakses basis data.";
            lblStatus.setForeground(Color.RED);
            lblStatus.setText("Kegagalan sistem: operasi dibatalkan.");
            JOptionPane.showMessageDialog(
                    this,
                    pesan,
                    "Kesalahan Aplikasi",
                    JOptionPane.ERROR_MESSAGE);
        }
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

    private void setKontrolAktif(boolean aktif) {
        btnTambah.setEnabled(aktif);
        btnUbah.setEnabled(aktif);
        btnHapus.setEnabled(aktif);
        btnBersihkan.setEnabled(aktif);
        btnCari.setEnabled(aktif);
        btnResetCari.setEnabled(aktif);
        txtCari.setEnabled(aktif);
    }

    private void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan Validasi", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InventarisService service = new InventarisService(new JdbcBarangDao());
            AplikasiInventaris app = new AplikasiInventaris(service);
            app.setVisible(true);
        });
    }
}
