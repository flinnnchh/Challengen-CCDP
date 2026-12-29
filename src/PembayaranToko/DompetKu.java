package PembayaranToko;

public class DompetKu {
    public int cekSaldo(){
        int saldo = 100000;
        System.out.println("DompetKu: Mengecek saldo "+saldo+" Rupiah");
        return saldo;
    }

    public void transferSaldo(int nominal){
        System.out.println("Dompetku Mentransfer sebesar : "+nominal);
    }
}
