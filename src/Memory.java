public class Memory {
    int sizeGb; MemoryType type;
    public Memory(int sizeGb, MemoryType type) { this.sizeGb = sizeGb; this.type = type; }
    @Override public String toString() { return sizeGb + "GB " + type; }
}
