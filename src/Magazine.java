public class Magazine implements Printable, Nameable, Priceable {
    private final String title; private final int issue; private final double price;
    public Magazine(String title, int issue, double price) {
        this.title = title; this.issue = issue; this.price = price;
    }
    @Override public void print() { System.out.println("Magazine: " + title + ", issue " + issue + " (" + price + ")"); }
    @Override public String getName() { return title; }
    @Override public double getPrice() { return price; }
}
