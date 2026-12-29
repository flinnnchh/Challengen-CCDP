package PembayaranToko;

public class PembayaranTunai implements Pembayaran{
    public void bayar(int jumlah) {
        System.out.println("Membayar tunai sebesar Rp" + jumlah);
    }
}
