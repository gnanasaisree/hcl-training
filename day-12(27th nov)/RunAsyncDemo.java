import java.util.concurrent.CompletableFuture;

public class RunAsyncDemo {
    public static void main(String[] args) {
        System.out.println("place the order");
        CompletableFuture<Void> email = CompletableFuture.runAsync(() -> {
            System.out.println("send con mail");
        });
        System.out.println("update order status");
        System.out.println("generating order id");

        System.out.println(email.join());
        System.out.println("order delivered");
    }
}
