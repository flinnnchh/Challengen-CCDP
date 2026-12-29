package challenge1.pesananminuman.designpattern;

public class Susu extends TambahanMinuman {
    public Susu(Minuman minuman) {
        super(minuman);
    }

    @Override
    public String getDeskripsi() {
        return minuman.getDeskripsi() + " + Susu";
    }

    @Override
    public int getHarga() {
        return minuman.getHarga() + 5000;
    }
}
