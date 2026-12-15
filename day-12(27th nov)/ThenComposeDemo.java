import java.util.concurrent.CompletableFuture;

public class ThenComposeDemo {
    public static void main(String[] args) {
        CompletableFuture<String> result = CompletableFuture.supplyAsync(() -> {
            return "OrderID202";
        }).thenCompose(id -> {
            return CompletableFuture.supplyAsync(() -> {
                return "Order ID: " + id;
            });
        });
        System.out.println(result.join());
    }
}
