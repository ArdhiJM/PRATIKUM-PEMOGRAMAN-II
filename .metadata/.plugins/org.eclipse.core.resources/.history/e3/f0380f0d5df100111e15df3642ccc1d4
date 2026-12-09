package inventaris.dao;

import inventaris.model.Barang;
import java.sql.SQLException;
import java.util.List;

public interface BarangDao {
    List<Barang> findAll() throws SQLException;

    List<Barang> searchByKodeOrNama(String keyword) throws SQLException;

    boolean existsByKode(String kode) throws SQLException;

    void insert(Barang barang) throws SQLException;

    boolean update(Barang barang) throws SQLException;

    boolean deleteByKode(String kode) throws SQLException;
}
