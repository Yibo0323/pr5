public class Book implements Printable, Nameable, Priceable {
    private final String title; private final String author; private final double price;
    public Book(String title, String author, double price) {
        this.title = title; this.author = author; this.price = price;
    }
    @Override public void print() { System.out.println("Book: " + title + " — " + author + " (" + price + ")"); }
    @Override public String getName() { return title; }
    @Override public double getPrice() { return price; }
}
