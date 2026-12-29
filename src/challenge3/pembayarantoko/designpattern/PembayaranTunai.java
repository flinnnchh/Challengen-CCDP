package challenge3.pembayarantoko.designpattern;

public class PembayaranTunai implements Pembayaran {
    @Override
    public void bayar(int jumlah) {
        System.out.println("Pembayaran tunai sebesar Rp" + jumlah + " berhasil.");
    }
}
