public class Pesanan {
    private Pelanggan pelanggan;
    private Produk produk;
    private int jumlah;

    public Pesanan(Pelanggan pelanggan, Produk produk, int jumlah) {
        this.pelanggan = pelanggan;
        this.produk = produk;
        this.jumlah = jumlah;
    }

    public int hitungTotal() {
        return produk.getHarga() * jumlah;
    }

    public void tampilkanDetail() {
        System.out.println("Pelanggan : " + pelanggan.getNama());
        System.out.println("Produk    : " + produk.getNamaProduk());
        System.out.println("Jumlah    : " + jumlah);
        System.out.println("Total     : Rp" + hitungTotal());
        System.out.println("---------------------------");
    }
}
