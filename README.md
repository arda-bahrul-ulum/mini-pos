# Mini POS - Restoran Jaya

Aplikasi console Java sederhana untuk pemesanan makanan dan minuman di restoran.

## Cara Compile & Run

```bash
# Compile
javac -d out src/Menu.java src/Main.java

# Run
java -cp out Main
```

## Format Input Pesanan

```
Nama Menu = jumlah
```

Maksimal 4 item. Kosongkan dan tekan Enter jika selesai memesan.

## Contoh Skenario untuk Demo

### Skenario 1: Subtotal > 100.000 (diskon 10% + promo BOGO minuman)

```
Nasi Padang = 2
Es Teh = 4
Jus Alpukat = 1
(Enter kosong)
```

### Skenario 2: 50.000 < Subtotal <= 100.000 (hanya promo BOGO minuman)

```
Nasi Goreng = 2
Es Jeruk = 2
(Enter kosong)
(Enter kosong)
```

### Skenario 3: Subtotal <= 50.000 (tanpa diskon/promo)

```
Mie Ayam = 1
Es Teh = 1
(Enter kosong)
(Enter kosong)
```

## Menu Tersedia

| No | Nama          | Harga     | Kategori |
|----|---------------|-----------|----------|
| 1  | Nasi Padang   | Rp 35.000 | Makanan  |
| 2  | Nasi Goreng   | Rp 25.000 | Makanan  |
| 3  | Mie Ayam      | Rp 20.000 | Makanan  |
| 4  | Ayam Bakar    | Rp 30.000 | Makanan  |
| 5  | Es Teh        | Rp 5.000  | Minuman  |
| 6  | Es Jeruk      | Rp 8.000  | Minuman  |
| 7  | Jus Alpukat   | Rp 15.000 | Minuman  |
| 8  | Kopi Susu     | Rp 12.000 | Minuman  |

## Aturan Biaya

- Pajak: 10% dari subtotal (setelah potongan)
- Biaya Layanan: Rp 20.000
- Diskon 10%: jika subtotal > Rp 100.000
- Promo BOGO (Beli 1 Gratis 1) minuman termurah: jika subtotal > Rp 50.000
