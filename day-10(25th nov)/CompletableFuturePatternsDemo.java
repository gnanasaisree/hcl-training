import java.util.concurrent.*;


public class CompletableFuturePatternsDemo {
    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(3);

        CompletableFuture<String> paymentFuture = CompletableFuture.supplyAsync(() -> {
            if (true) {
                throw new RuntimeException("Payment gateway timeout");
            }
            return "PAID";
        }, pool).exceptionally(ex -> {
            System.out.println("Fallback triggered: " + ex.getMessage());
            return "RETRY_PENDING";
        });

        CompletableFuture<String> notificationFuture = CompletableFuture.supplyAsync(
            () -> "SMS_SENT", pool
        );

        CompletableFuture<Void> allDone = CompletableFuture.allOf(paymentFuture, notificationFuture);
        allDone.join();

        System.out.println("Payment status: " + paymentFuture.join());
        System.out.println("Notification status: " + notificationFuture.join());

        pool.shutdown();
    }
}
