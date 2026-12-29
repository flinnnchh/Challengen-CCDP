package challenge1.pesananminuman.nodesignpattern;

public class KopiHitamGulaAren extends KopiHitam {
    @Override
    public String getDeskripsi() {
        return super.getDeskripsi() + " + Gula Aren";
    }

    @Override
    public int getHarga() {
        return super.getHarga() + 3000;
    }
}
