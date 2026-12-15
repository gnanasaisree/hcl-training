import java.util.*;

public class ShoppingApplication {

    // 1. Functional Interface with no parameters
    @FunctionalInterface
    interface WelcomeMessage {
        void display();
    }

    // 2. Functional Interface with one parameter
    @FunctionalInterface
    interface GSTCalculator {
        double calculate(double price);
    }

    // 3. Functional Interface with multiple parameters
    @FunctionalInterface
    interface BillCalculator {
        double calculate(double price, int quantity);
    }

    // 4. Functional Interface for Single Expression Discount
    @FunctionalInterface
    interface DiscountCalculator {
        double applyDiscount(double amount);
    }

    // 5. Functional Interface for Multi-statement Payable Amount Calculation
    @FunctionalInterface
    interface FinalPayableCalculator {
        double calculateFinal(double price, int quantity);
    }

    public static void main(String[] args) {
        // --- Lambda Implementations ---

        // • Display a shopping welcome message (no parameters)
        WelcomeMessage welcome = () -> System.out.println("Welcome to our Shopping Application!");

        // • Calculate 18% GST on a product price (one parameter)
        GSTCalculator gst = (price) -> price * 0.18;

        // • Calculate the total bill using price and quantity (multiple parameters)
        BillCalculator bill = (price, quantity) -> price * quantity;

        // • Calculate a 10% discount (single expression)
        DiscountCalculator discount = (amount) -> amount * 0.10;

        // • Calculate the final payable amount after applying a 10% discount (multiple statements)
        FinalPayableCalculator finalPayable = (price, quantity) -> {
            double total = price * quantity;
            double discountAmount = total * 0.10;
            return total - discountAmount;
        };

        // --- Program Execution ---

        // Test Data
        double itemPrice = 500.0;
        int itemQuantity = 3;

        // Execute and Display Results
        welcome.display();

        System.out.println("Product Price: ₹" + itemPrice);
        System.out.println("Quantity: " + itemQuantity);

        double totalBill = bill.calculate(itemPrice, itemQuantity);
        System.out.println("Total Bill (Before Tax & Discount): ₹" + totalBill);

        double gstAmount = gst.calculate(itemPrice);
        System.out.println("18% GST on single item price: ₹" + gstAmount);

        double totalDiscount = discount.applyDiscount(totalBill);
        System.out.println("10% Discount Amount on Total Bill: ₹" + totalDiscount);

        double payableAmount = finalPayable.calculateFinal(itemPrice, itemQuantity);
        System.out.println("Final Payable Amount (After 10% Discount): ₹" + payableAmount);
    }
}
