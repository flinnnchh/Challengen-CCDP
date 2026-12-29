package challenge3.pembayarantoko.nodesignpattern;

public class DompetKu {
    public int cekSaldo() {
        int saldo = 500000;
        System.out.println("[DompetKu] Saldo saat ini: Rp" + saldo);
        return saldo;
    }

    public void transferSaldo(int nominal) {
        System.out.println("[DompetKu] Transfer saldo sebesar Rp" + nominal + " berhasil.");
    }
}
