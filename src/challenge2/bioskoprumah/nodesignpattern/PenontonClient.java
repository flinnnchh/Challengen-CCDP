package challenge2.bioskoprumah.nodesignpattern;

public class PenontonClient {
    public static void main(String[] args) {
        // Tanpa Facade: client harus mengelola semua subsistem dan urutannya satu per satu
        Proyektor proyektor = new Proyektor();
        Speaker speaker = new Speaker();
        Lampu lampu = new Lampu();

        System.out.println("=== Memulai Mode Bioskop Rumah (Manual) ===");
        lampu.redupkan();
        proyektor.nyalakan();
        speaker.nyalakan();
        speaker.aturVolume(70);
        System.out.println("Selamat menonton!");

        System.out.println();

        System.out.println("=== Mengakhiri Mode Bioskop Rumah (Manual) ===");
        speaker.matikan();
        proyektor.matikan();
        lampu.terangkan();
        System.out.println("Bioskop rumah dimatikan.");
    }
}
