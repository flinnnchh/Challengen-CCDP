package PembayaranToko;

public class TokoClient {
    public static void main(String[] args) {
        Pembayaran tunai = new PembayaranTunai();
        tunai.bayar(50000);

        System.out.println();

        Pembayaran digital = new PembayaranDigital();
        digital.bayar(75000);

        System.out.println();
        digital.bayar(150000);
    }
}
