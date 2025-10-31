public class Monitor {
    double sizeInch; String resolution;
    public Monitor(double sizeInch, String resolution) { this.sizeInch = sizeInch; this.resolution = resolution; }
    @Override public String toString() { return sizeInch + "\" " + resolution; }
}
