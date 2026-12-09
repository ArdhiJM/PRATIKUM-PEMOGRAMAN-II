package inventaris;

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
        this.kode = kode.trim().toUpperCase();
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama barang wajib diisi.");
        }
        this.nama = nama.trim();
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        if (kategori == null || kategori.trim().isEmpty()) {
            throw new IllegalArgumentException("Kategori wajib dipilih.");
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
        if (harga < 0) {
            throw new IllegalArgumentException("Harga satuan tidak boleh negatif.");
        }
        this.harga = harga;
    }

    // Perhitungan nilai persediaan = jumlah x harga (aman dari overflow)
    public long getNilaiPersediaan() {
        return Math.multiplyExact((long) jumlah, harga);
    }
}