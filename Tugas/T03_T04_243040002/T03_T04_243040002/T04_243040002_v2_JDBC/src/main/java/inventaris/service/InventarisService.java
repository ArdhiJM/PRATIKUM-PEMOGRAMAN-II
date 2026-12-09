package inventaris.service;

import inventaris.dao.BarangDao;
import inventaris.model.Barang;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

public class InventarisService {

    private final BarangDao barangDao;

    public InventarisService(BarangDao barangDao) {
        this.barangDao = Objects.requireNonNull(barangDao, "BarangDao wajib diisi.");
    }

    public List<Barang> ambilSemuaBarang() throws DataAccessException {
        try {
            return barangDao.findAll();
        } catch (IllegalStateException e) {
            throw new DataAccessException(e.getMessage(), e);
        } catch (SQLException e) {
            throw terjemahkanSqlException("Gagal memuat daftar barang dari basis data.", e);
        }
    }

    public List<Barang> cariBarang(String kataKunci) throws DataAccessException {
        try {
            if (kataKunci == null || kataKunci.trim().isEmpty()) {
                return barangDao.findAll();
            }
            return barangDao.searchByKodeOrNama(kataKunci.trim());
        } catch (IllegalStateException e) {
            throw new DataAccessException(e.getMessage(), e);
        } catch (SQLException e) {
            throw terjemahkanSqlException("Gagal melakukan pencarian barang pada basis data.", e);
        }
    }

    public void tambahBarang(Barang barang) throws DataAccessException {
        Objects.requireNonNull(barang, "Data barang tidak boleh null.");
        try {
            if (barangDao.existsByKode(barang.getKode())) {
                throw new IllegalArgumentException(
                        "Kode barang '" + barang.getKode() + "' sudah terdaftar di basis data.");
            }
            barangDao.insert(barang);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (IllegalStateException e) {
            throw new DataAccessException(e.getMessage(), e);
        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState()) || e.getErrorCode() == 1062) {
                throw new IllegalArgumentException(
                        "Kode barang '" + barang.getKode() + "' sudah terdaftar (duplikat).");
            }
            throw terjemahkanSqlException("Gagal menyimpan barang baru ke basis data.", e);
        }
    }

    public void ubahBarang(Barang barang) throws DataAccessException {
        Objects.requireNonNull(barang, "Data barang tidak boleh null.");
        try {
            boolean berhasil = barangDao.update(barang);
            if (!berhasil) {
                throw new DataAccessException(
                        "Data barang dengan kode '" + barang.getKode() + "' tidak ditemukan di basis data.");
            }
        } catch (IllegalStateException e) {
            throw new DataAccessException(e.getMessage(), e);
        } catch (SQLException e) {
            throw terjemahkanSqlException("Gagal memperbarui data barang di basis data.", e);
        }
    }

    public void hapusBarang(String kode) throws DataAccessException {
        if (kode == null || kode.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode barang yang akan dihapus tidak valid.");
        }
        try {
            boolean berhasil = barangDao.deleteByKode(kode.trim());
            if (!berhasil) {
                throw new DataAccessException(
                        "Data barang dengan kode '" + kode.trim() + "' sudah tidak tersedia di basis data.");
            }
        } catch (IllegalStateException e) {
            throw new DataAccessException(e.getMessage(), e);
        } catch (SQLException e) {
            throw terjemahkanSqlException("Gagal menghapus data barang dari basis data.", e);
        }
    }

    private DataAccessException terjemahkanSqlException(String konteks, SQLException e) {
        String state = e.getSQLState() != null ? e.getSQLState() : "-";
        String detail;
        if (state.startsWith("08")) {
            detail = "Koneksi ke server basis data terputus atau tidak dapat dijangkau.";
        } else if ("28000".equals(state)) {
            detail = "Autentikasi basis data ditolak. Periksa PP2_DB_USER dan PP2_DB_PASSWORD.";
        } else if ("42S02".equals(state)) {
            detail = "Tabel 'barang' tidak ditemukan. Pastikan skema SQL sudah dijalankan.";
        } else {
            detail = "Periksa konfigurasi koneksi, status layanan MySQL, dan izin akun.";
        }
        return new DataAccessException(
                konteks + "\n" + detail + " (SQLState: " + state + ", Kode: " + e.getErrorCode() + ")", e);
    }
}
