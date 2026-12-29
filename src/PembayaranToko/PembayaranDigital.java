package PembayaranToko;

public class PembayaranDigital implements Pembayaran{
    private DompetKu dompet;

    public PembayaranDigital() {
        this.dompet = new DompetKu();
    }

    public void bayar(int jumlah) {
        int saldo = dompet.cekSaldo();
        if (saldo >= jumlah) {
            dompet.transferSaldo(jumlah);
        } else {
            System.out.println("Saldo tidak cukup untuk membayar Rp" + jumlah);
        }
    }
}
