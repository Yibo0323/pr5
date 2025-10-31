public class Computer implements Priceable, Printable {
    Brand brand; String model;
    Processor cpu; Memory ram; Monitor monitor;
    double price;

    public Computer(Brand brand, String model, Processor cpu, Memory ram, Monitor monitor, double price) {
        this.brand = brand; this.model = model; this.cpu = cpu; this.ram = ram; this.monitor = monitor; this.price = price;
    }

    @Override public double getPrice() { return price; }

    @Override public void print() {
        System.out.println(brand + " " + model + " | " + cpu + " | " + ram + " | " + monitor + " | $" + price);
    }
}
