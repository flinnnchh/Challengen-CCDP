package challenge3.pembayarantoko.designpattern;

public class TokoClient {
    public static void main(String[] args) {
        Pembayaran tunai = new PembayaranTunai();
        tunai.bayar(50000);

        System.out.println();

        Pembayaran digital = new PembayaranDigital();
        digital.bayar(125000);
    }
}
