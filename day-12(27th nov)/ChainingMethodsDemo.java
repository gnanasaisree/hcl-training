import java.util.concurrent.CompletableFuture;

public class ChainingMethodsDemo {
    public static void main(String[] args) {

        CompletableFuture<Integer> foodprice = CompletableFuture.supplyAsync(() -> {
            System.out.println("cal food price is ...");
            return 400;
        });

        CompletableFuture<Double> finalprice = foodprice.thenApply(price -> {
            return price + (price * 5 / 100.0);
        });

        CompletableFuture<Void> display = finalprice.thenAccept(ammount -> {
            System.out.println("your total bill is: " + ammount);
        });
        display.join();

        CompletableFuture<Double> delivery = CompletableFuture.supplyAsync(() -> {
            System.out.println("cal the delivery charges");
            return 50.0;
        });

        CompletableFuture<Double> totalPrice = finalprice.thenCombine(delivery, (food, charge) -> {
            return food + charge;
        });
        System.out.println(totalPrice.join());
    }
}
