import java.util.*;

public class Shop implements Printable {
    private final List<Computer> computers = new ArrayList<>();

    public void add(Computer c) { computers.add(c); }
    public boolean removeByModel(String model) { return computers.removeIf(c -> c.model.equalsIgnoreCase(model)); }
    public Optional<Computer> find(Brand brand, String model) {
        return computers.stream().filter(c -> c.brand == brand && c.model.equalsIgnoreCase(model)).findFirst();
    }

    @Override public void print() {
        System.out.println("== Computers in Shop ==");
        computers.forEach(Computer::print);
    }
}
