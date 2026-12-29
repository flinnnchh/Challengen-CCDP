package challenge1.pesananminuman;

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
        return minuman.getHarga() + 4000;
    }
}
