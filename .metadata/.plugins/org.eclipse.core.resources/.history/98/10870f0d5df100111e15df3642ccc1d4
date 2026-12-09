package inventaris.dao;

import inventaris.db.DbConfig;
import inventaris.model.Barang;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcBarangDao implements BarangDao {

    @Override
    public List<Barang> findAll() throws SQLException {
        String sql = "SELECT kode, nama, kategori, jumlah, harga "
                   + "FROM barang ORDER BY kode ASC";
        List<Barang> daftar = new ArrayList<>();

        try (Connection conn = DbConfig.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(mapRow(rs));
            }
        }
        return daftar;
    }

    @Override
    public List<Barang> searchByKodeOrNama(String keyword) throws SQLException {
        String sql = "SELECT kode, nama, kategori, jumlah, harga "
                   + "FROM barang "
                   + "WHERE kode LIKE ? ESCAPE '\\' OR nama LIKE ? ESCAPE '\\' "
                   + "ORDER BY kode ASC";
        String pola = "%" + escapeLike(keyword) + "%";
        List<Barang> daftar = new ArrayList<>();

        try (Connection conn = DbConfig.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pola);
            ps.setString(2, pola);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(mapRow(rs));
                }
            }
        }
        return daftar;
    }

    @Override
    public boolean existsByKode(String kode) throws SQLException {
        String sql = "SELECT 1 FROM barang WHERE kode = ?";

        try (Connection conn = DbConfig.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public void insert(Barang barang) throws SQLException {
        String sql = "INSERT INTO barang (kode, nama, kategori, jumlah, harga) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DbConfig.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, barang.getKode());
            ps.setString(2, barang.getNama());
            ps.setString(3, barang.getKategori());
            ps.setInt(4, barang.getJumlah());
            ps.setLong(5, barang.getHarga());

            int barisTerdampak = ps.executeUpdate();
            if (barisTerdampak != 1) {
                throw new SQLException("Penyimpanan data gagal: tidak ada baris yang ditambahkan.");
            }
        }
    }

    @Override
    public boolean update(Barang barang) throws SQLException {
        String sql = "UPDATE barang SET nama = ?, kategori = ?, jumlah = ?, harga = ? "
                   + "WHERE kode = ?";

        try (Connection conn = DbConfig.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, barang.getNama());
            ps.setString(2, barang.getKategori());
            ps.setInt(3, barang.getJumlah());
            ps.setLong(4, barang.getHarga());
            ps.setString(5, barang.getKode());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteByKode(String kode) throws SQLException {
        String sql = "DELETE FROM barang WHERE kode = ?";

        try (Connection conn = DbConfig.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);
            return ps.executeUpdate() > 0;
        }
    }

    private Barang mapRow(ResultSet rs) throws SQLException {
        return new Barang(
                rs.getString("kode"),
                rs.getString("nama"),
                rs.getString("kategori"),
                rs.getInt("jumlah"),
                rs.getLong("harga")
        );
    }

    private String escapeLike(String teks) {
        if (teks == null) {
            return "";
        }
        return teks.replace("\\", "\\\\")
                   .replace("%", "\\%")
                   .replace("_", "\\_");
    }
}
