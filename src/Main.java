import java.util.Scanner;

public class Main {

    // ==================== ARRAY MENU ====================

    static Menu[] daftarMenu = new Menu[8];

    static void initMenu() {
        daftarMenu[0] = new Menu("Nasi Padang",   35000, Menu.Kategori.MAKANAN);
        daftarMenu[1] = new Menu("Nasi Goreng",    25000, Menu.Kategori.MAKANAN);
        daftarMenu[2] = new Menu("Mie Ayam",       20000, Menu.Kategori.MAKANAN);
        daftarMenu[3] = new Menu("Ayam Bakar",     30000, Menu.Kategori.MAKANAN);
        daftarMenu[4] = new Menu("Es Teh",         5000,  Menu.Kategori.MINUMAN);
        daftarMenu[5] = new Menu("Es Jeruk",       8000,  Menu.Kategori.MINUMAN);
        daftarMenu[6] = new Menu("Jus Alpukat",    15000, Menu.Kategori.MINUMAN);
        daftarMenu[7] = new Menu("Kopi Susu",      12000, Menu.Kategori.MINUMAN);
    }

    // ==================== TAMPILKAN MENU ====================

    static void tampilkanMenu() {
        System.out.println("========================================");
        System.out.println("       DAFTAR MENU RESTORAN JAYA       ");
        System.out.println("========================================");

        System.out.println("\n--- Kategori: MAKANAN ---");
        System.out.printf("  1. %-15s Rp %,d%n", daftarMenu[0].getNama(), daftarMenu[0].getHarga());
        System.out.printf("  2. %-15s Rp %,d%n", daftarMenu[1].getNama(), daftarMenu[1].getHarga());
        System.out.printf("  3. %-15s Rp %,d%n", daftarMenu[2].getNama(), daftarMenu[2].getHarga());
        System.out.printf("  4. %-15s Rp %,d%n", daftarMenu[3].getNama(), daftarMenu[3].getHarga());

        System.out.println("\n--- Kategori: MINUMAN ---");
        System.out.printf("  5. %-15s Rp %,d%n", daftarMenu[4].getNama(), daftarMenu[4].getHarga());
        System.out.printf("  6. %-15s Rp %,d%n", daftarMenu[5].getNama(), daftarMenu[5].getHarga());
        System.out.printf("  7. %-15s Rp %,d%n", daftarMenu[6].getNama(), daftarMenu[6].getHarga());
        System.out.printf("  8. %-15s Rp %,d%n", daftarMenu[7].getNama(), daftarMenu[7].getHarga());

        System.out.println("========================================\n");
    }

    // ==================== CARI MENU (switch-case) ====================

    static Menu cariMenu(String nama) {
        if (nama == null) {
            return null;
        }

        String key = nama.toLowerCase().trim();
        switch (key) {
            case "nasi padang":  return daftarMenu[0];
            case "nasi goreng":  return daftarMenu[1];
            case "mie ayam":     return daftarMenu[2];
            case "ayam bakar":   return daftarMenu[3];
            case "es teh":       return daftarMenu[4];
            case "es jeruk":     return daftarMenu[5];
            case "jus alpukat":  return daftarMenu[6];
            case "kopi susu":    return daftarMenu[7];
            default:             return null;
        }
    }

    // ==================== HITUNG & CETAK STRUK ====================

    // ==================== PESANAN (maks 4 item) ====================

    static Menu[] pesananMenu = new Menu[4];
    static int[] pesananQty = new int[4];

    static void bacaPesanan(Scanner sc, int slot) {
        System.out.printf("Pesanan %d (kosongkan jika selesai): ", slot + 1);
        String line = sc.nextLine().trim();

        if (line.isEmpty()) {
            pesananMenu[slot] = null;
            pesananQty[slot] = 0;
            return;
        }

        if (!line.contains("=")) {
            System.out.println("  >> Format tidak valid! Gunakan: Nama Menu = jumlah");
            pesananMenu[slot] = null;
            pesananQty[slot] = 0;
            return;
        }

        String[] bagian = line.split("=", 2);
        String namaInput = bagian[0].trim();
        String qtyInput = bagian[1].trim();

        int qty = 0;
        try {
            qty = Integer.parseInt(qtyInput);
        } catch (NumberFormatException e) {
            System.out.println("  >> Jumlah tidak valid! Harus berupa angka.");
        }

        if (qty <= 0) {
            System.out.println("  >> Jumlah harus lebih dari 0.");
            pesananMenu[slot] = null;
            pesananQty[slot] = 0;
            return;
        }

        Menu ditemukan = cariMenu(namaInput);
        if (ditemukan == null) {
            System.out.println("  >> Menu \"" + namaInput + "\" tidak ditemukan.");
            pesananMenu[slot] = null;
            pesananQty[slot] = 0;
        } else {
            pesananMenu[slot] = ditemukan;
            pesananQty[slot] = qty;
            System.out.printf("  >> %s x%d ditambahkan.%n", ditemukan.getNama(), qty);
        }
    }

    static void hitungDanCetakStruk() {
        // --- Hitung total per slot ---
        int totalSlot0 = 0;
        int totalSlot1 = 0;
        int totalSlot2 = 0;
        int totalSlot3 = 0;

        if (pesananMenu[0] != null) { totalSlot0 = pesananMenu[0].getHarga() * pesananQty[0]; }
        if (pesananMenu[1] != null) { totalSlot1 = pesananMenu[1].getHarga() * pesananQty[1]; }
        if (pesananMenu[2] != null) { totalSlot2 = pesananMenu[2].getHarga() * pesananQty[2]; }
        if (pesananMenu[3] != null) { totalSlot3 = pesananMenu[3].getHarga() * pesananQty[3]; }

        int subtotal = totalSlot0 + totalSlot1 + totalSlot2 + totalSlot3;

        // --- Diskon 10% (if-else if) ---
        int diskon = 0;
        if (subtotal > 100000) {
            diskon = (int) (subtotal * 0.10);
        } else if (subtotal > 50000) {
            diskon = 0;
        } else {
            diskon = 0;
        }

        // --- Promo BOGO minuman termurah (nested if) ---
        String bogoNama = "";
        int bogoHarga = Integer.MAX_VALUE;
        int bogoSlot = -1;

        if (pesananMenu[0] != null) {
            if (pesananMenu[0].getKategori() == Menu.Kategori.MINUMAN) {
                if (pesananMenu[0].getHarga() < bogoHarga) {
                    bogoHarga = pesananMenu[0].getHarga();
                    bogoNama = pesananMenu[0].getNama();
                    bogoSlot = 0;
                }
            }
        }
        if (pesananMenu[1] != null) {
            if (pesananMenu[1].getKategori() == Menu.Kategori.MINUMAN) {
                if (pesananMenu[1].getHarga() < bogoHarga) {
                    bogoHarga = pesananMenu[1].getHarga();
                    bogoNama = pesananMenu[1].getNama();
                    bogoSlot = 1;
                }
            }
        }
        if (pesananMenu[2] != null) {
            if (pesananMenu[2].getKategori() == Menu.Kategori.MINUMAN) {
                if (pesananMenu[2].getHarga() < bogoHarga) {
                    bogoHarga = pesananMenu[2].getHarga();
                    bogoNama = pesananMenu[2].getNama();
                    bogoSlot = 2;
                }
            }
        }
        if (pesananMenu[3] != null) {
            if (pesananMenu[3].getKategori() == Menu.Kategori.MINUMAN) {
                if (pesananMenu[3].getHarga() < bogoHarga) {
                    bogoHarga = pesananMenu[3].getHarga();
                    bogoNama = pesananMenu[3].getNama();
                    bogoSlot = 3;
                }
            }
        }

        int bogoFreeQty = 0;
        int potonganBogo = 0;
        if (subtotal > 50000) {
            if (bogoSlot != -1) {
                bogoFreeQty = pesananQty[bogoSlot] / 2;
                potonganBogo = bogoFreeQty * bogoHarga;
            }
        }

        // --- Pajak & biaya layanan ---
        int setelahPotongan = subtotal - diskon - potonganBogo;
        if (setelahPotongan < 0) { setelahPotongan = 0; }

        int pajak = (int) (setelahPotongan * 0.10);
        int biayaLayanan = 20000;
        int grandTotal = setelahPotongan + pajak + biayaLayanan;

        // ==================== CETAK STRUK ====================
        System.out.println();
        System.out.println("========================================");
        System.out.println("          STRUK RESTORAN JAYA           ");
        System.out.println("========================================");
        System.out.println("Item Pesanan:");
        System.out.println("----------------------------------------");

        if (pesananMenu[0] != null) {
            System.out.printf("  %-15s %dx @ Rp %,d = Rp %,d%n", pesananMenu[0].getNama(), pesananQty[0], pesananMenu[0].getHarga(), totalSlot0);
        }
        if (pesananMenu[1] != null) {
            System.out.printf("  %-15s %dx @ Rp %,d = Rp %,d%n", pesananMenu[1].getNama(), pesananQty[1], pesananMenu[1].getHarga(), totalSlot1);
        }
        if (pesananMenu[2] != null) {
            System.out.printf("  %-15s %dx @ Rp %,d = Rp %,d%n", pesananMenu[2].getNama(), pesananQty[2], pesananMenu[2].getHarga(), totalSlot2);
        }
        if (pesananMenu[3] != null) {
            System.out.printf("  %-15s %dx @ Rp %,d = Rp %,d%n", pesananMenu[3].getNama(), pesananQty[3], pesananMenu[3].getHarga(), totalSlot3);
        }

        System.out.println("----------------------------------------");
        System.out.printf("  Subtotal:              Rp %,d%n", subtotal);

        if (diskon > 0) {
            System.out.printf("  Diskon 10%%:           -Rp %,d%n", diskon);
        }

        if (potonganBogo > 0) {
            System.out.printf("  Promo BOGO (%s):%n", bogoNama);
            System.out.printf("    Gratis %d pcs:      -Rp %,d%n", bogoFreeQty, potonganBogo);
        }

        if (diskon > 0 || potonganBogo > 0) {
            System.out.printf("  Setelah Potongan:      Rp %,d%n", setelahPotongan);
        }

        System.out.printf("  Pajak (10%%):           Rp %,d%n", pajak);
        System.out.printf("  Biaya Layanan:         Rp %,d%n", biayaLayanan);
        System.out.println("========================================");
        System.out.printf("  GRAND TOTAL:           Rp %,d%n", grandTotal);
        System.out.println("========================================");
        System.out.println("    Terima kasih telah berkunjung!       ");
        System.out.println("========================================");
    }

    // ==================== MAIN ====================

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        initMenu();
        tampilkanMenu();

        System.out.println("Masukkan pesanan (maks 4 item).");
        System.out.println("Format: Nama Menu = jumlah");
        System.out.println("Contoh: Nasi Padang = 2");
        System.out.println("Kosongkan dan tekan Enter jika selesai.\n");

        bacaPesanan(sc, 0);
        bacaPesanan(sc, 1);
        bacaPesanan(sc, 2);
        bacaPesanan(sc, 3);

        int jumlahItemDipesan = 0;
        if (pesananMenu[0] != null) { jumlahItemDipesan = jumlahItemDipesan + 1; }
        if (pesananMenu[1] != null) { jumlahItemDipesan = jumlahItemDipesan + 1; }
        if (pesananMenu[2] != null) { jumlahItemDipesan = jumlahItemDipesan + 1; }
        if (pesananMenu[3] != null) { jumlahItemDipesan = jumlahItemDipesan + 1; }

        if (jumlahItemDipesan == 0) {
            System.out.println("\nTidak ada pesanan. Program selesai.");
        } else {
            hitungDanCetakStruk();
        }

        sc.close();
    }
}
