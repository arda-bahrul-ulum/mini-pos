public class Menu {

    public enum Kategori {
        MAKANAN,
        MINUMAN
    }

    private final String nama;
    private final int harga;
    private final Kategori kategori;

    public Menu(String nama, int harga, Kategori kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public Kategori getKategori() {
        return kategori;
    }
}
