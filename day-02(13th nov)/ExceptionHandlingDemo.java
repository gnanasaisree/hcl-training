
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive"); // unchecked
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance! Available: " + balance); // checked
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount + ", Remaining: " + balance);
    }
}

public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(5000);

        try {
            account.withdraw(2000);
            account.withdraw(4000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Checked Exception caught: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Unchecked Exception caught: " + e.getMessage());
        } finally {
            System.out.println("Transaction session closed.");
        }
    }
}
