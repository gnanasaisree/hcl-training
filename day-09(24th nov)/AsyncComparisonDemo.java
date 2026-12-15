import java.util.concurrent.*;


public class AsyncComparisonDemo {
    public static void main(String[] args) {
        long start = System.currentTimeMillis();

        // Independent I/O-like tasks run concurrently with CompletableFuture
        CompletableFuture<String> userProfile = CompletableFuture.supplyAsync(() -> {
            sleepQuietly(100);
            return "User: Sneha";
        });

        CompletableFuture<Integer> rewardPoints = CompletableFuture.supplyAsync(() -> {
            sleepQuietly(100);
            return 250;
        });

        String summary = userProfile.thenCombine(rewardPoints,
            (profile, pts) -> profile + " | Reward Points: " + pts).join();

        long elapsed = System.currentTimeMillis() - start;
        System.out.println(summary + " (completed in ~" + elapsed + " ms)");
    }

    private static void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
