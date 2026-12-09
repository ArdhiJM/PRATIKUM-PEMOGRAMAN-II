package inventaris.model;

import java.util.Objects;

public class Barang {
    private String kode;
    private String nama;
    private String kategori;
    private int jumlah;
    private long harga;

    public Barang(String kode, String nama, String kategori, int jumlah, long harga) {
        setKode(kode);
        setNama(nama);
        setKategori(kategori);
        setJumlah(jumlah);
        setHarga(harga);
    }

    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        if (kode == null || kode.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode barang wajib diisi.");
        }
        String bersih = kode.trim();
        if (bersih.length() > 20) {
            throw new IllegalArgumentException("Kode barang maksimal 20 karakter.");
        }
        this.kode = bersih;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama barang wajib diisi.");
        }
        String bersih = nama.trim();
        if (bersih.length() > 100) {
            throw new IllegalArgumentException("Nama barang maksimal 100 karakter.");
        }
        this.nama = bersih;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        if (kategori == null || kategori.trim().isEmpty()) {
            throw new IllegalArgumentException("Kategori barang wajib dipilih.");
        }
        this.kategori = kategori.trim();
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        if (jumlah < 0) {
            throw new IllegalArgumentException("Jumlah stok tidak boleh negatif.");
        }
        this.jumlah = jumlah;
    }

    public long getHarga() {
        return harga;
    }

    public void setHarga(long harga) {
        if (harga < 0L) {
            throw new IllegalArgumentException("Harga barang tidak boleh negatif.");
        }
        this.harga = harga;
    }

    public long getNilaiPersediaan() {
        return Math.multiplyExact((long) jumlah, harga);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Barang)) return false;
        Barang barang = (Barang) o;
        return Objects.equals(kode, barang.kode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kode);
    }
}
