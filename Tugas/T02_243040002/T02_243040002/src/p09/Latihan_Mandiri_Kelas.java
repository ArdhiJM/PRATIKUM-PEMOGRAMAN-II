package p09;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Latihan_Mandiri_Kelas {
    // Batas maksimum stok sesuai Langkah Eksperimen 5
    private static final int MAX_STOK = 1_000_000;

    static void tampil() {
        JFrame f = new JFrame("Form Inventori - Modul 09");
        CardLayout layout = new CardLayout();
        JPanel kartu = new JPanel(layout);

        // --- 1. KARTU FORM ---
        JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JTextField nama = new JTextField(16);
        JTextField stok = new JTextField(16);
        JButton tinjau = new JButton("Tinjau");
        JButton bersihkan = new JButton("Bersihkan");

        form.add(new JLabel("Nama:"));
        form.add(nama);
        form.add(new JLabel("Stok:"));
        form.add(stok);
        form.add(new JLabel("Navigasi:"));
        form.add(tinjau);
        form.add(new JLabel("Opsi:"));
        form.add(bersihkan);

        // --- 2. KARTU RINGKASAN ---
        JPanel ringkas = new JPanel(new BorderLayout(10, 10));
        ringkas.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JLabel hasil = new JLabel();
        JButton kembali = new JButton("Kembali");

        ringkas.add(new JLabel("<html><b>Hasil Ringkasan Data:</b></html>"), BorderLayout.NORTH);
        ringkas.add(hasil, BorderLayout.CENTER);
        ringkas.add(kembali, BorderLayout.SOUTH);

        // Pendaftaran Kartu
        kartu.add(form, "form");
        kartu.add(ringkas, "ringkas");

        // --- 3. EVENT HANDLING TOMBOL TINJAU ---
        tinjau.addActionListener(e -> {
            String teksNama = nama.getText().trim();
            String teksStok = stok.getText().trim();

            // Validasi Nama Kosong
            if (teksNama.isBlank()) {
                JOptionPane.showMessageDialog(f, "Nama wajib diisi!", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
                nama.requestFocusInWindow();
                return;
            }

            // Validasi Stok Kosong / Format Angka / Rentang
            try {
                int nilai = Integer.parseInt(teksStok);

                if (nilai < 0 || nilai > MAX_STOK) {
                    JOptionPane.showMessageDialog(f, 
                        "Stok harus berupa bilangan bulat antara 0 sampai " + MAX_STOK + "!", 
                        "Validasi Gagal", 
                        JOptionPane.WARNING_MESSAGE);
                    stok.requestFocusInWindow();
                    stok.selectAll();
                    return;
                }

                // Jika data sah: Perbarui ringkasan & beralih kartu
                hasil.setText("Ringkasan " + teksNama + ": " + nilai);
                layout.show(kartu, "ringkas");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(f, 
                    "Nama wajib diisi; stok bilangan bulat >= 0 dan <= " + MAX_STOK, 
                    "Validasi Gagal", 
                    JOptionPane.WARNING_MESSAGE);
                stok.requestFocusInWindow();
                stok.selectAll();
            }
        });

        // --- 4. EVENT HANDLING TOMBOL BERSIHKAN (Langkah 6) ---
        bersihkan.addActionListener(e -> {
            nama.setText("");
            stok.setText("");
            nama.requestFocusInWindow();
        });

        // --- 5. EVENT HANDLING TOMBOL KEMBALI ---
        kembali.addActionListener(e -> layout.show(kartu, "form"));

        // Konfigurasi Frame Utama
        f.add(kartu);
        f.pack();
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Latihan_Mandiri_Kelas::tampil);
    }
}