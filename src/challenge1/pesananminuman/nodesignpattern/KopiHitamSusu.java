package challenge1.pesananminuman.nodesignpattern;

public class KopiHitamSusu extends KopiHitam {
    @Override
    public String getDeskripsi() {
        return super.getDeskripsi() + " + Susu";
    }

    @Override
    public int getHarga() {
        return super.getHarga() + 4000;
    }
}
