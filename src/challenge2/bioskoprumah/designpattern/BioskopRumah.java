package challenge2.bioskoprumah.designpattern;

public class BioskopRumah {
    private Proyektor proyektor;
    private Speaker speaker;
    private Lampu lampu;

    public BioskopRumah() {
        this.proyektor = new Proyektor();
        this.speaker = new Speaker();
        this.lampu = new Lampu();
    }

    public void mulaiNonton() {
        System.out.println("=== Memulai Mode Bioskop Rumah ===");
        lampu.redupkan();
        proyektor.nyalakan();
        speaker.nyalakan();
        speaker.aturVolume(70);
        System.out.println("Selamat menonton!");
    }

    public void selesaiNonton() {
        System.out.println("=== Mengakhiri Mode Bioskop Rumah ===");
        speaker.matikan();
        proyektor.matikan();
        lampu.terangkan();
        System.out.println("Bioskop rumah dimatikan.");
    }
}
