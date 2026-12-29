package challenge3.pembayarantoko.nodesignpattern;

public class TokoClient {
    public static void main(String[] args) {
        // Tanpa Adapter: client harus menangani sendiri perbedaan method antara PembayaranTunai dan DompetKu
        prosesPembayaran("TUNAI", 50000);
        System.out.println();
        prosesPembayaran("DIGITAL", 125000);
    }

    private static void prosesPembayaran(String metode, int jumlah) {
        if (metode.equals("TUNAI")) {
            PembayaranTunai tunai = new PembayaranTunai();
            tunai.bayar(jumlah);
        } else if (metode.equals("DIGITAL")) {
            DompetKu dompet = new DompetKu();
            System.out.println("Memproses pembayaran digital sebesar Rp" + jumlah + "...");
            if (dompet.cekSaldo() >= jumlah) {
                dompet.transferSaldo(jumlah);
                System.out.println("Pembayaran digital selesai.");
            } else {
                System.out.println("Saldo DompetKu tidak mencukupi.");
            }
        }
    }
}
