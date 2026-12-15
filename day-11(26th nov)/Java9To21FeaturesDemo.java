
sealed interface PaymentMethod permits CardPayment, UpiPayment {}

record CardPayment(String lastFourDigits, double amount) implements PaymentMethod {}

record UpiPayment(String upiId, double amount) implements PaymentMethod {}

public class Java9To21FeaturesDemo {
    static String describePayment(PaymentMethod method) {
        // Switch expression + pattern matching (Java 21)
        return switch (method) {
            case CardPayment(var last4, var amt) -> "Card ending " + last4 + " paid ₹" + amt;
            case UpiPayment(var id, var amt) when amt > 10000 -> "High-value UPI (" + id + ") paid ₹" + amt;
            case UpiPayment(var id, var amt) -> "UPI (" + id + ") paid ₹" + amt;
        };
    }

    public static void main(String[] args) {
        var card = new CardPayment("4321", 2500.0); // var local type inference
        var upi = new UpiPayment("ravi@upi", 15000.0);

        System.out.println(describePayment(card));
        System.out.println(describePayment(upi));

        // Text block (Java 15+)
        String receipt = """
                === Payment Receipt ===
                Status : SUCCESS
                Mode   : Modern Java 21
                =======================
                """;
        System.out.println(receipt);
    }
}
