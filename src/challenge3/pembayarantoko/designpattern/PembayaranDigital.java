package challenge3.pembayarantoko.designpattern;

public class PembayaranDigital implements Pembayaran {
    private DompetKu dompet;

    public PembayaranDigital() {
        this.dompet = new DompetKu();
    }

    @Override
    public void bayar(int jumlah) {
        System.out.println("Memproses pembayaran digital sebesar Rp" + jumlah + "...");
        if (dompet.cekSaldo() >= jumlah) {
            dompet.transferSaldo(jumlah);
            System.out.println("Pembayaran digital selesai.");
        } else {
            System.out.println("Saldo DompetKu tidak mencukupi.");
        }
    }
}
