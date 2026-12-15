interface Discountable {
    double applyDiscount(double amount);
}

abstract class Payment {
    protected String referenceId;

    public Payment(String referenceId) {
        this.referenceId = referenceId;
    }

    public abstract void pay(double amount);

    public void printReceipt(double amount) {
        System.out.println("Receipt [" + referenceId + "]: Paid ₹" + amount);
    }
}

class CardPayment extends Payment implements Discountable {
    public CardPayment(String referenceId) {
        super(referenceId);
    }

    @Override
    public double applyDiscount(double amount) {
        return amount * 0.95;
    }

    @Override
    public void pay(double amount) {
        double discounted = applyDiscount(amount);
        System.out.println("Processing Card Payment (" + referenceId + ")");
        printReceipt(discounted);
    }

    // Method overloading
    public void pay(double amount, String currency) {
        System.out.println("Currency: " + currency);
        pay(amount);
    }
}

class NetBankingPayment extends Payment {
    public NetBankingPayment(String referenceId) {
        super(referenceId);
    }

    @Override
    public void pay(double amount) {
        System.out.println("Processing NetBanking Payment (" + referenceId + ")");
        printReceipt(amount);
    }
}

public class InheritanceAndPolymorphismDemo {
    public static void main(String[] args) {
        // Runtime polymorphism via parent reference
        Payment p1 = new CardPayment("TXN-101");
        Payment p2 = new NetBankingPayment("TXN-102");

        p1.pay(2000.0);
        p2.pay(1500.0);

        CardPayment card = new CardPayment("TXN-103");
        card.pay(3000.0, "INR");
    }
}
