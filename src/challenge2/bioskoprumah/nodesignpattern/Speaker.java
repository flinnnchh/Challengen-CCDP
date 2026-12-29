package challenge2.bioskoprumah.nodesignpattern;

public class Speaker {
    public void nyalakan() {
        System.out.println("Speaker dinyalakan.");
    }

    public void aturVolume(int level) {
        System.out.println("Volume speaker diatur ke level " + level + ".");
    }

    public void matikan() {
        System.out.println("Speaker dimatikan.");
    }
}
