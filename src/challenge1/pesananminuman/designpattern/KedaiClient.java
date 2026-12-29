package challenge1.pesananminuman.designpattern;

public class KedaiClient {
    public static void main(String[] args) {
        Minuman pesanan1 = new KopiHitam();
        System.out.println("Pesanan 1: " + pesanan1.getDeskripsi() + " | Harga: Rp" + pesanan1.getHarga());

        Minuman pesanan2 = new Susu(new KopiHitam());
        System.out.println("Pesanan 2: " + pesanan2.getDeskripsi() + " | Harga: Rp" + pesanan2.getHarga());

        Minuman pesanan3 = new GulaAren(new KopiHitam());
        System.out.println("Pesanan 3: " + pesanan3.getDeskripsi() + " | Harga: Rp" + pesanan3.getHarga());

        Minuman pesanan4 = new GulaAren(new Susu(new KopiHitam()));
        System.out.println("Pesanan 4: " + pesanan4.getDeskripsi() + " | Harga: Rp" + pesanan4.getHarga());
    }
}
