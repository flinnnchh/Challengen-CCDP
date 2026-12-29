package challenge1.pesananminuman.nodesignpattern;

public class KedaiClient {
    public static void main(String[] args) {
        // Tanpa Decorator: setiap kombinasi topping harus dibuat kelas subclass sendiri
        KopiHitam pesanan1 = new KopiHitam();
        System.out.println("Pesanan 1: " + pesanan1.getDeskripsi() + " | Harga: Rp" + pesanan1.getHarga());

        KopiHitam pesanan2 = new KopiHitamSusu();
        System.out.println("Pesanan 2: " + pesanan2.getDeskripsi() + " | Harga: Rp" + pesanan2.getHarga());

        KopiHitam pesanan3 = new KopiHitamGulaAren();
        System.out.println("Pesanan 3: " + pesanan3.getDeskripsi() + " | Harga: Rp" + pesanan3.getHarga());

        KopiHitam pesanan4 = new KopiHitamSusuGulaAren();
        System.out.println("Pesanan 4: " + pesanan4.getDeskripsi() + " | Harga: Rp" + pesanan4.getHarga());
    }
}
