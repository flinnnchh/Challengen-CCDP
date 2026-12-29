package challenge7.sensorsuhu;

public class SensorImpor implements SensorSuhu {
    private TermometerFahrenheit termometer;

    public SensorImpor() {
        this.termometer = new TermometerFahrenheit();
    }

    @Override
    public double getCelsius() {
        double fahrenheit = termometer.getFahrenheit();
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }
}
