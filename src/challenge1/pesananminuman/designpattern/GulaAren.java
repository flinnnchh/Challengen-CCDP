package challenge1.pesananminuman.designpattern;

public class GulaAren extends TambahanMinuman {
    public GulaAren(Minuman minuman) {
        super(minuman);
    }

    @Override
    public String getDeskripsi() {
        return minuman.getDeskripsi() + " + Gula Aren";
    }

    @Override
    public int getHarga() {
        return minuman.getHarga() + 3000;
    }
}
