public class Car implements Nameable {
    private final String name;
    public Car(String model) { this.name = model; }
    @Override public String getName() { return name; }
}
