package DAY8;
import java.io.*;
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
        if (amount > balance) {
            throw new InsufficientBalanceException("Error: Not enough balance!");
        }
        if (balance - amount < 500) {
            throw new InsufficientBalanceException("No withdraw possible: Minimum balance 500 required");
        }
        balance -= amount;
        System.out.println("Withdraw successful! Remaining balance: " + balance);
    }
}
public class RuntimeInputWithdraw {
    public static void main(String[] args) throws IOException, InsufficientBalanceException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter initial balance: ");
        double initialBalance = Double.parseDouble(br.readLine());
        BankAccount account = new BankAccount(initialBalance);
        System.out.print("Enter amount to withdraw: ");
        double amount = Double.parseDouble(br.readLine());
        account.withdraw(amount);
        System.out.println("Transaction attempt finished.");
    }
}

