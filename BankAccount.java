import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class BankAccount implements BankOperations {
    private final String accountNumber;
    private final String accountHolder;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    public BankAccount(String accountNumber, String accountHolder, double openingBalance) {
        if (accountNumber == null || accountNumber.trim().isEmpty())
            throw new IllegalArgumentException("Account number cannot be empty.");
        if (accountHolder == null || accountHolder.trim().isEmpty())
            throw new IllegalArgumentException("Account holder cannot be empty.");
        if (openingBalance < 0)
            throw new IllegalArgumentException("Opening balance cannot be negative.");

        this.accountNumber = accountNumber.trim();
        this.accountHolder = accountHolder.trim();
        this.balance = openingBalance;
        if (openingBalance > 0)
            transactions.add(new Transaction("OPENING", openingBalance, balance));
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }

    protected void addTransaction(String type, double amount) {
        transactions.add(new Transaction(type, amount, balance));
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }
        balance += amount;
        addTransaction("DEPOSIT", amount);
        System.out.printf("₹%.2f deposited successfully.%n", amount);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }
        balance -= amount;
        addTransaction("WITHDRAW", amount);
        System.out.printf("₹%.2f withdrawn successfully.%n", amount);
        return true;
    }

    @Override
    public double checkBalance() { return balance; }

    public abstract String getAccountType();

    @Override
    public void showTransactionHistory() {
        System.out.println("\n--- Transaction History ---");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        for (Transaction transaction : Collections.unmodifiableList(transactions))
            System.out.println(transaction);
    }

    public void displayAccountDetails() {
        System.out.println("\nAccount Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + getAccountType());
        System.out.printf("Balance        : ₹%.2f%n", balance);
    }
}
