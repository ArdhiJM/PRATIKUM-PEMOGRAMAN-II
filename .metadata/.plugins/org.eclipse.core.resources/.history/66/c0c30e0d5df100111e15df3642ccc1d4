CREATE DATABASE IF NOT EXISTS inventaris_t04_243040002
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE inventaris_t04_243040002;

CREATE TABLE IF NOT EXISTS barang (
    kode VARCHAR(20) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    kategori VARCHAR(50) NOT NULL,
    jumlah INT NOT NULL,
    harga BIGINT NOT NULL,
    CONSTRAINT chk_barang_jumlah CHECK (jumlah >= 0),
    CONSTRAINT chk_barang_harga CHECK (harga >= 0)
);

-- Data awal 10 barang dengan 3 kategori (melanjutkan dataset Tugas 3)
INSERT INTO barang (kode, nama, kategori, jumlah, harga) VALUES
('BRG-001', 'Laptop Asus Vivobook', 'Elektronik', 5, 8500000),
('BRG-002', 'Mouse Wireless Logitech', 'Elektronik', 15, 250000),
('BRG-003', 'Keyboard Mechanical', 'Elektronik', 8, 650000),
('BRG-004', 'Kertas A4 80gsm (1 Rim)', 'ATK', 40, 55000),
('BRG-005', 'Pulpen Gel Hitam Box', 'ATK', 25, 36000),
('BRG-006', 'Buku Tulis Kampus', 'ATK', 60, 45000),
('BRG-007', 'Spidol Whiteboard', 'ATK', 30, 12000),
('BRG-008', 'Kursi Kerja Ergonomis', 'Perlengkapan', 6, 1450000),
('BRG-009', 'Meja Komputer Kayu', 'Perlengkapan', 4, 1200000),
('BRG-010', 'Rak Arsip Besi 4 Tingkat', 'Perlengkapan', 3, 950000);

SELECT kode, nama, kategori, jumlah, harga, (jumlah * harga) AS nilai_persediaan
FROM barang
ORDER BY kode ASC;
