package challenge2.bioskoprumah.designpattern;

public class PenontonClient {
    public static void main(String[] args) {
        BioskopRumah bioskop = new BioskopRumah();
        bioskop.mulaiNonton();
        System.out.println();
        bioskop.selesaiNonton();
    }
}
