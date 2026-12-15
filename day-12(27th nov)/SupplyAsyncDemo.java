import java.util.concurrent.CompletableFuture;

public class SupplyAsyncDemo {
    public static void main(String[] args) {
        System.out.println("place the order");
        CompletableFuture<Integer> email = CompletableFuture.supplyAsync(() -> {
            System.out.println("send con mail");
            return 101;
        });
        System.out.println("update order status");
        System.out.println("generating order id");

        System.out.println(email.join());
        System.out.println("order delivered");
    }
}
