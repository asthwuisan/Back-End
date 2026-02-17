public class Main {
    public static void main(String[] args) {

        // 3 Produk
        Produk p1 = new Produk("Laptop", 8000000);
        Produk p2 = new Produk("Smartphone", 3500000);
        Produk p3 = new Produk("Headset", 500000);

        // 3 Pelanggan
        Pelanggan plg1 = new Pelanggan("Kenny");
        Pelanggan plg2 = new Pelanggan("Maria");
        Pelanggan plg3 = new Pelanggan("Jonathan");

        // 3 Pesanan
        Pesanan psn1 = new Pesanan(plg1, p1, 1);
        Pesanan psn2 = new Pesanan(plg2, p2, 2);
        Pesanan psn3 = new Pesanan(plg3, p3, 3);

        // Tampilkan Output
        psn1.tampilkanDetail();
        psn2.tampilkanDetail();
        psn3.tampilkanDetail();
    }
}
