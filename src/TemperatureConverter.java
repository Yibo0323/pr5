public class TemperatureConverter implements Convertible {
    public enum Unit { C, K, F }

    @Override
    public double convert(double value, Unit from, Unit to) {
        if (from == to) return value;
        double c;
        switch (from) {
            case C: c = value; break;
            case K: c = value - 273.15; break;
            case F: c = (value - 32.0) * (5.0 / 9.0); break;
            default: throw new IllegalArgumentException();
        }
        switch (to) {
            case C: return c;
            case K: return c + 273.15;
            case F: return c * (9.0 / 5.0) + 32.0;
            default: throw new IllegalArgumentException();
        }
    }
}
