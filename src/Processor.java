public class Processor {
    String model; int cores; double freqGhz;
    public Processor(String model, int cores, double freqGhz) {
        this.model = model; this.cores = cores; this.freqGhz = freqGhz;
    }
    @Override public String toString() { return model + " " + cores + "C @" + freqGhz + "GHz"; }
}
