import java.util.Scanner;

public class ConsoleComputerInput implements ComputerInput {
    @Override
    public Computer read(Scanner sc) {
        // Порядок ввода:
        // BRAND MODEL CPU_MODEL CORES FREQ RAM_GB RAM_TYPE MON_SIZE MON_RES PRICE
        Brand brand = Brand.valueOf(sc.next().toUpperCase());
        String model = sc.next();
        String cpuModel = sc.next();
        int cores = sc.nextInt();
        double freq = sc.nextDouble();
        int ramGb = sc.nextInt();
        MemoryType mt = MemoryType.valueOf(sc.next().toUpperCase());
        double monSize = sc.nextDouble();
        String monRes = sc.next();
        double price = sc.nextDouble();

        return new Computer(brand, model,
                new Processor(cpuModel, cores, freq),
                new Memory(ramGb, mt),
                new Monitor(monSize, monRes),
                price);
    }
}
