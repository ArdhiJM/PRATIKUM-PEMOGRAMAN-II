package p10;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class Main {

    static void tampil() {
        // Data awal dengan tipe numerik Integer pada ID dan Stok
        Object[][] data = {
            {1, "Buku", 100},
            {2, "Pensil", 20},
            {3, "Penghapus", 3}
        };

        // Model tabel dengan pembatasan edit sel dan definisi tipe kolom
        DefaultTableModel model = new DefaultTableModel(data, new String[]{"ID", "Nama", "Stok"}) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false; // Mencegah sel diedit langsung lewat klik dua kali
            }

            @Override
            public Class<?> getColumnClass(int c) {
                return (c == 1) ? String.class : Integer.class;
            }
        };

        JTable tabel = new JTable(model);
        tabel.setAutoCreateRowSorter(true); // Mengaktifkan fitur sorting pada header kolom

        JButton lihat = new JButton("Lihat ID");
        JFrame f = new JFrame("Daftar barang");

        lihat.addActionListener(e -> {
            int view = tabel.getSelectedRow();
            if (view < 0) {
                JOptionPane.showMessageDialog(f, "Pilih satu baris barang terlebih dahulu!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
                return; // Mencegah pemrosesan indeks -1
            }
            // Konversi indeks tampilan (view) ke indeks data asli (model)
            int baris = tabel.convertRowIndexToModel(view);
            JOptionPane.showMessageDialog(f, "ID Barang Terpilih: " + model.getValueAt(baris, 0));
        });

        JPanel panelBawah = new JPanel(new BorderLayout());
        panelBawah.add(lihat, BorderLayout.CENTER);

        f.add(new JScrollPane(tabel), BorderLayout.CENTER);
        f.add(panelBawah, BorderLayout.SOUTH);
        f.setSize(500, 300);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::tampil);
    }
}