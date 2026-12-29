package challenge1.pesananminuman.nodesignpattern;

public class KopiHitamSusuGulaAren extends KopiHitam {
    @Override
    public String getDeskripsi() {
        return super.getDeskripsi() + " + Susu + Gula Aren";
    }

    @Override
    public int getHarga() {
        return super.getHarga() + 4000 + 3000;
    }
}
