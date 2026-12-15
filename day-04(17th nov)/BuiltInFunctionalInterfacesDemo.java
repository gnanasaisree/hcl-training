import java.util.*;
import java.util.function.*;


public class BuiltInFunctionalInterfacesDemo {
    public static void main(String[] args) {
        // Predicate<T>: tests a condition and returns boolean
        Predicate<Double> isHighValue = amount -> amount >= 1000.0;

        // Function<T, R>: transforms input T to result R
        Function<Double, Double> applyTenPercentGst = amount -> amount * 1.10;

        // Consumer<T>: consumes an input and performs an action
        Consumer<String> logger = System.out::println; // method reference

        // Supplier<T>: supplies a value without input
        Supplier<String> invoiceIdSupplier = () -> "INV-" + (int) (Math.random() * 10000);

        double price = 1500.0;
        if (isHighValue.test(price)) {
            double finalAmount = applyTenPercentGst.apply(price);
            logger.accept("Invoice " + invoiceIdSupplier.get() + " -> Final Amount: ₹" + finalAmount);
        }

        // Method reference with list sorting and printing
        List<String> items = Arrays.asList("Laptop", "Mouse", "Keyboard");
        items.sort(String::compareToIgnoreCase);
        items.forEach(System.out::println);
    }
}
