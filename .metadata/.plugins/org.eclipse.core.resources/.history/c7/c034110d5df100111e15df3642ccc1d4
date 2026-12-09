package inventaris.ui;

import inventaris.model.Barang;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class BarangTableModel extends AbstractTableModel {

    private static final long serialVersionUID = 1L;

    private static final String[] KOLOM = {
        "Kode", "Nama Barang", "Kategori", "Jumlah", "Harga Satuan", "Nilai Persediaan"
    };

    private final List<Barang> daftarBarang = new ArrayList<>();

    public void setData(List<Barang> dataBaru) {
        daftarBarang.clear();
        if (dataBaru != null) {
            daftarBarang.addAll(dataBaru);
        }
        fireTableDataChanged();
    }

    public Barang getBarangAt(int rowIndex) {
        return daftarBarang.get(rowIndex);
    }

    public long hitungTotalNilaiPersediaan() {
        long total = 0L;
        for (Barang b : daftarBarang) {
            total = Math.addExact(total, b.getNilaiPersediaan());
        }
        return total;
    }

    @Override
    public int getRowCount() {
        return daftarBarang.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int column) {
        return KOLOM[column];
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
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Barang b = daftarBarang.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return b.getKode();
            case 1:
                return b.getNama();
            case 2:
                return b.getKategori();
            case 3:
                return b.getJumlah();
            case 4:
                return b.getHarga();
            case 5:
                return b.getNilaiPersediaan();
            default:
                return null;
        }
    }
}
