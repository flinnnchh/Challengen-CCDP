package challenge7.sensorsuhu;

public class MonitorClient {
    public static void main(String[] args) {
        SensorSuhu sensorLokal = new SensorLokal();
        System.out.println("Suhu Sensor Lokal : " + sensorLokal.getCelsius() + " C");

        SensorSuhu sensorImpor = new SensorImpor();
        System.out.println("Suhu Sensor Impor : " + sensorImpor.getCelsius() + " C");
    }
}
