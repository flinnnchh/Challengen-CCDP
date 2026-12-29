package challenge1.pesananminuman.designpattern;

public abstract class TambahanMinuman implements Minuman {
    protected Minuman minuman;

    public TambahanMinuman(Minuman minuman) {
        this.minuman = minuman;
    }

    @Override
    public String getDeskripsi() {
        return minuman.getDeskripsi();
    }

    @Override
    public int getHarga() {
        return minuman.getHarga();
    }
}
