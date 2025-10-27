public class ItemMenu {
    public String nama;
    public int harga;

    public ItemMenu(String nama, int harga) {
        this.nama = nama;
        this.harga = harga;
    }

    @Override
    public String toString() {
        return nama + " (Rp " + harga + ")";
    }
}
