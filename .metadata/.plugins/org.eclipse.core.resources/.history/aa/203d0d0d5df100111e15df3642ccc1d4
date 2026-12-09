package inventaris.repo;

import inventaris.model.Barang;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class InMemoryBarangRepository {

    private final List<Barang> penyimpanan = new ArrayList<>();

    public InMemoryBarangRepository() {
        isiDataAwal();
    }

    private void isiDataAwal() {
        penyimpanan.add(new Barang("BRG-001", "Laptop Asus Vivobook", "Elektronik", 5, 8500000L));
        penyimpanan.add(new Barang("BRG-002", "Mouse Wireless Logitech", "Elektronik", 15, 250000L));
        penyimpanan.add(new Barang("BRG-003", "Keyboard Mechanical", "Elektronik", 8, 650000L));
        penyimpanan.add(new Barang("BRG-004", "Kertas A4 80gsm (1 Rim)", "ATK", 40, 55000L));
        penyimpanan.add(new Barang("BRG-005", "Pulpen Gel Hitam Box", "ATK", 25, 36000L));
        penyimpanan.add(new Barang("BRG-006", "Buku Tulis Kampus", "ATK", 60, 45000L));
        penyimpanan.add(new Barang("BRG-007", "Spidol Whiteboard", "ATK", 30, 12000L));
        penyimpanan.add(new Barang("BRG-008", "Kursi Kerja Ergonomis", "Perlengkapan", 6, 1450000L));
        penyimpanan.add(new Barang("BRG-009", "Meja Komputer Kayu", "Perlengkapan", 4, 1200000L));
        penyimpanan.add(new Barang("BRG-010", "Rak Arsip Besi 4 Tingkat", "Perlengkapan", 3, 950000L));
    }

    public List<Barang> ambilSemua() {
        return Collections.unmodifiableList(new ArrayList<>(penyimpanan));
    }

    public boolean adaKode(String kode) {
        if (kode == null) {
            return false;
        }
        String target = kode.trim();
        for (Barang b : penyimpanan) {
            if (b.getKode().equalsIgnoreCase(target)) {
                return true;
            }
        }
        return false;
    }

    public void tambah(Barang barang) {
        Objects.requireNonNull(barang, "Data barang tidak boleh null.");
        if (adaKode(barang.getKode())) {
            throw new IllegalArgumentException(
                    "Kode barang '" + barang.getKode() + "' sudah terdaftar (duplikat).");
        }
        penyimpanan.add(barang);
    }

    public void ubah(Barang barangBaru) {
        Objects.requireNonNull(barangBaru, "Data barang tidak boleh null.");
        for (int i = 0; i < penyimpanan.size(); i++) {
            if (penyimpanan.get(i).getKode().equalsIgnoreCase(barangBaru.getKode())) {
                penyimpanan.set(i, barangBaru);
                return;
            }
        }
        throw new IllegalArgumentException(
                "Data barang dengan kode '" + barangBaru.getKode() + "' tidak ditemukan.");
    }

    public void hapus(String kode) {
        if (kode == null || kode.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode barang tidak valid.");
        }
        String target = kode.trim();
        for (int i = 0; i < penyimpanan.size(); i++) {
            if (penyimpanan.get(i).getKode().equalsIgnoreCase(target)) {
                penyimpanan.remove(i);
                return;
            }
        }
        throw new IllegalArgumentException("Data barang dengan kode '" + target + "' tidak ditemukan.");
    }
}
