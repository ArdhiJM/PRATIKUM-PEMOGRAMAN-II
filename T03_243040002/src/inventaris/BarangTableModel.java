package inventaris;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class BarangTableModel extends AbstractTableModel {
    private final String[] kolom = {
        "Kode", "Nama Barang", "Kategori", "Jumlah", "Harga (Rp)", "Nilai Persediaan (Rp)"
    };
    private final List<Barang> daftarBarang = new ArrayList<>();

    public void tambahBarang(Barang barang) {
        daftarBarang.add(barang);
        int barisBaru = daftarBarang.size() - 1;
        fireTableRowsInserted(barisBaru, barisBaru);
    }

    public void ubahBarang(int barisModel, Barang barangBaru) {
        daftarBarang.set(barisModel, barangBaru);
        fireTableRowsUpdated(barisModel, barisModel);
    }

    public void hapusBarang(int barisModel) {
        daftarBarang.remove(barisModel);
        fireTableRowsDeleted(barisModel, barisModel);
    }

    public Barang getBarangAt(int barisModel) {
        return daftarBarang.get(barisModel);
    }

    public boolean isKodeSudahAda(String kode, int kecualiBarisModel) {
        String target = kode.trim().toUpperCase();
        for (int i = 0; i < daftarBarang.size(); i++) {
            if (i != kecualiBarisModel && daftarBarang.get(i).getKode().equalsIgnoreCase(target)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int getRowCount() {
        return daftarBarang.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public String getColumnName(int column) {
        return kolom[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        switch (columnIndex) {
            case 0:
            case 1:
            case 2:
                return String.class;
            case 3:
                return Integer.class;
            case 4:
            case 5:
                return Long.class;
            default:
                return Object.class;
        }
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Barang b = daftarBarang.get(rowIndex);
        switch (columnIndex) {
            case 0: return b.getKode();
            case 1: return b.getNama();
            case 2: return b.getKategori();
            case 3: return b.getJumlah();
            case 4: return b.getHarga();
            case 5: return b.getNilaiPersediaan();
            default: return null;
        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false; // Edit hanya melalui form agar tervalidasi
    }
}