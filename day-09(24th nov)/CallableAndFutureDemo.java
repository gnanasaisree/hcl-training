import java.util.concurrent.*;


public class CallableAndFutureDemo {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        Callable<Double> taxCalculationTask = () -> {
            Thread.sleep(100);
            return 1500.0 * 0.18;
        };

        Callable<String> inventoryCheckTask = () -> {
            Thread.sleep(80);
            return "IN_STOCK";
        };

        Future<Double> taxFuture = executor.submit(taxCalculationTask);
        Future<String> stockFuture = executor.submit(inventoryCheckTask);

        System.out.println("Checking stock: " + stockFuture.get());
        System.out.println("Calculated GST: ₹" + taxFuture.get());

        executor.shutdown();
    }
}
