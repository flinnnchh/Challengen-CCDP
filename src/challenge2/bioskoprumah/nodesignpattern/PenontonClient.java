package challenge2.bioskoprumah.nodesignpattern;

import challenge2.bioskoprumah.designpattern.Lampu;
import challenge2.bioskoprumah.designpattern.Proyektor;
import challenge2.bioskoprumah.designpattern.Speaker;

public class PenontonClient {
    public static void main(String[] args) {
        // Tanpa Facade: client harus mengelola semua subsistem dan urutannya satu per satu
        Proyektor proyektor = new Proyektor();
        Speaker speaker = new Speaker();
        Lampu lampu = new Lampu();

        System.out.println("=== Memulai Mode Bioskop Rumah ===");
        lampu.redupkan();
        proyektor.nyalakan();
        speaker.nyalakan();
        speaker.aturVolume(70);
        System.out.println("Selamat menonton!");

        System.out.println();

        System.out.println("=== Mengakhiri Mode Bioskop Rumah ===");
        speaker.matikan();
        proyektor.matikan();
        lampu.terangkan();
        System.out.println("Bioskop rumah dimatikan.");
    }
}
