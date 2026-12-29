package challenge3.pembayarantoko.designpattern;

public class DompetKu implements DompetDigital {
    @Override
    public int cekSaldo() {
        int saldo = 500000;
        System.out.println("[DompetKu] Saldo saat ini: Rp" + saldo);
        return saldo;
    }

    @Override
    public void transferSaldo(int nominal) {
        System.out.println("[DompetKu] Transfer saldo sebesar Rp" + nominal + " berhasil.");
    }
}
