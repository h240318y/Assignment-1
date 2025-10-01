import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

// Abstract Bank class
abstract class Bank {
    protected String accountName;
    protected double balance;

    public Bank(String accountName, double balance) {
        this.accountName = accountName;
        this.balance = balance;
    }

    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);
    public abstract double getBalance();

    // Utility method to log transactions
    protected void logTransaction(String message) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("Bank.txt", true))) {
            writer.println(message);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}

// Account class extends Bank
class Account extends Bank {

    public Account(String accountName, double balance) {
        super(accountName, balance);
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
            logTransaction(accountName + " deposited: " + amount + " | New balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: " + amount);
            logTransaction(accountName + " withdrew: " + amount + " | New balance: " + balance);
        } else {
            System.out.println("Withdrawal amount exceeded account balance.");
            logTransaction(accountName + " attempted withdrawal of " + amount + " | FAILED - Insufficient funds");
        }
    }

    @Override
    public double getBalance() {
        logTransaction(accountName + " checked balance: " + balance);
        return balance;
    }
}

// AccountTest class
public class AccountTest {
    public static void main(String[] args) {
        Account acc1 = new Account("John Doe", 500);

        acc1.deposit(200);   // valid
        acc1.withdraw(100);  // valid
        acc1.withdraw(700);  // invalid - exceeds balance
        acc1.deposit(-50);   // invalid deposit

        System.out.println("Final Balance: " + acc1.getBalance());
    }
}
 
