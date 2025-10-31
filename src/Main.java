import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        // 1,5: MovablePoint/Circle
        MovablePoint p = new MovablePoint(0, 0, 2, 3);
        p.moveRight(); p.moveUp();
        MovableCircle c = new MovableCircle(5, 5, 1, 1, 10);
        c.moveLeft();

        // 2: MovableRectangle
        MovableRectangle r = new MovableRectangle(0, 10, 10, 0, 2, 2);
        r.moveDown();

        // 3: Nameable
        Nameable n1 = new Planet("Mars");
        Nameable n2 = new Car("ModelS");
        Nameable n3 = new Animal("Wolf");

        // 4: Priceable
        Priceable pr = new Product("Mouse", 19.99);

        // 6–9: Printable + Book/Magazine + массив Printable
        Printable[] items = {
                new Book("Clean Code", "Robert C. Martin", 35.0),
                new Magazine("Science", 112, 5.5)
        };
        for (Printable it : items) it.print();

        // 10: магазин компьютеров
        Shop shop = new Shop();
        shop.add(new Computer(Brand.ASUS, "Vivo", new Processor("i5-1240P", 12, 4.4),
                new Memory(16, MemoryType.DDR5), new Monitor(15.6, "1920x1080"), 899.99));
        shop.add(new Computer(Brand.LENOVO, "ThinkPad", new Processor("Ryzen7-7840U", 8, 5.1),
                new Memory(32, MemoryType.DDR5), new Monitor(14.0, "2240x1400"), 1299.0));
        shop.print();
        Optional<Computer> found = shop.find(Brand.LENOVO, "ThinkPad");
        found.ifPresent(Computer::print);

        // 11: конвертер температур
        TemperatureConverter tc = new TemperatureConverter();
        double cToF = tc.convert(25.0, TemperatureConverter.Unit.C, TemperatureConverter.Unit.F); // 77.0

        // 12: StringBuilder с undo
        MyStringBuilderUndo sbu = new MyStringBuilderUndo().append("Hello").append(" World");
        sbu.delete(5, 6).insert(5, ","); // "Hello,World"
        sbu.undo(); // → "HelloWorld"

        // 13: Observable StringBuilder
        MyObservableStringBuilder obs = new MyObservableStringBuilder();
        obs.addObserver(newValue -> System.out.println("SB changed -> " + newValue));
        obs.append("Hi").append("!").replace(2, 3, "!!");

        // Выводы для проверки
        System.out.println(p);
        System.out.println(c);
        System.out.println(r);
        System.out.println(n1.getName() + ", " + n2.getName() + ", " + n3.getName());
        System.out.println(pr.getPrice());
        System.out.println("25C -> F = " + cToF);
        System.out.println("Undo SB: " + sbu);
    }
}
