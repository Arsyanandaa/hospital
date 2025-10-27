import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;

public class AplikasiNotaRestoran extends JFrame {
    private JComboBox<ItemMenu> menuUtama, menuTambahan;
    private JTextField qtyUtama, qtyTambahan;
    private JTextArea areaNota;
    private JTextField inputNamaPelanggan;
    private JButton tombolHitung;

    // Data Menu
    private final ItemMenu[] menuMakanan = {
            new ItemMenu("Steak Wagyu", 75000),
            new ItemMenu("Chicken Katsu", 35000),
            new ItemMenu("Air Mineral", 5000)
    };
    private final ItemMenu[] menuMinuman = {
            new ItemMenu("Es Kopi Susu", 22000),
            new ItemMenu("Lemon Tea", 18000),
            new ItemMenu("Nasi Putih", 6000)
    };

    public AplikasiNotaRestoran() {
        setTitle("Aplikasi Restoran: Nota & Pelanggan");
        setSize(550, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout(FlowLayout.LEFT, 15, 15));

        // Panel Input Pelanggan
        add(new JLabel("Nama Pelanggan:"));
        inputNamaPelanggan = new JTextField(20);
        add(inputNamaPelanggan);

        // Panel Menu Utama
        add(new JLabel("Pilih Menu Utama:"));
        menuUtama = new JComboBox<>(menuMakanan);
        add(menuUtama);

        add(new JLabel("Jumlah:"));
        qtyUtama = new JTextField(5);
        add(qtyUtama);

        // Panel Menu Tambahan
        add(new JLabel("Pilih Menu Tambahan:"));
        menuTambahan = new JComboBox<>(menuMinuman);
        add(menuTambahan);

        add(new JLabel("Jumlah:"));
        qtyTambahan = new JTextField(5);
        add(qtyTambahan);

        // Tombol
        tombolHitung = new JButton("Hitung & Buat Nota");
        tombolHitung.addActionListener(e -> buatNota());
        add(tombolHitung);

        // Area Nota
        areaNota = new JTextArea(15, 45);
        areaNota.setEditable(false);
        areaNota.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        add(new JScrollPane(areaNota));

        setVisible(true);
    }

    private void buatNota() {
     try {
         // Ambil nilai dari JTextField
         int jumlah1 = Integer.parseInt(qtyUtama.getText().trim());
         int jumlah2 = Integer.parseInt(qtyTambahan.getText().trim());

         // Simpan jumlah pesanan
         AmbilJumlahPesanan result = new AmbilJumlahPesanan(jumlah1, jumlah2);

         // Ambil item dari JComboBox
         ItemMenu item1 = (ItemMenu) menuUtama.getSelectedItem();
         ItemMenu item2 = (ItemMenu) menuTambahan.getSelectedItem();

         // Ambil nama pelanggan
         String namaPelanggan = inputNamaPelanggan.getText().trim().isEmpty() ?
                 "Tamu" : inputNamaPelanggan.getText().trim();

         // Hitung subtotal
         int subTotal1 = hitungSubTotal(item1.harga, result.jumlah1());
         int subTotal2 = hitungSubTotal(item2.harga, result.jumlah2());

         int totalBayar = subTotal1 + subTotal2;

         // Tampilkan nota
         tampilkanNota(namaPelanggan, item1, result.jumlah1(), subTotal1,
                 item2, result.jumlah2(), subTotal2, totalBayar);

     } catch (NumberFormatException ex) {
         JOptionPane.showMessageDialog(this, "Jumlah harus berupa angka bulat.",
                 "Error Input", JOptionPane.ERROR_MESSAGE);
     }
         }

    // Record untuk menyimpan jumlah pesanan
    private record AmbilJumlahPesanan(int jumlah1, int jumlah2) {}

    // Hitung subtotal
    private int hitungSubTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    private void tampilkanNota(String namaPelanggan, ItemMenu i1, int q1, int t1,
                               ItemMenu i2, int q2, int t2, int total) {
        StringBuilder sb = new StringBuilder();
        System.out.println("pppp");
        sb.append("========== NOTA PEMESANAN ==========\n");
        sb.append(String.format("Pelanggan: %s\n", namaPelanggan));
        sb.append("------------------------------------\n");
        sb.append(String.format("1. %-15s x %-2d = Rp %,10d\n", i1.nama, q1, t1));
        sb.append(String.format("2. %-15s x %-2d = Rp %,10d\n", i2.nama, q2, t2));
        sb.append("------------------------------------\n");
        sb.append(String.format("SUBTOTAL: %26s %,10d\n", "Rp", total));
        sb.append("====================================\n");

        areaNota.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AplikasiNotaRestoran::new);
    }
}
