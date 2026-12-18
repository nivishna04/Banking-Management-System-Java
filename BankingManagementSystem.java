import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class BankingManagementSystem {
    private static final Scanner input = new Scanner(System.in);
    private static final Map<String, BankAccount> accounts = new LinkedHashMap<>();

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("===== BANKING MANAGEMENT SYSTEM =====");
        while (running) {
            System.out.println("\n1. Create Account\n2. Deposit\n3. Withdraw\n4. Check Balance");
            System.out.println("5. Transaction History\n6. View All Accounts\n7. Exit");
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1: createAccount(); break;
                case 2: {
                    BankAccount a = findAccount();
                    if (a != null) a.deposit(readDouble("Deposit amount: "));
                    break;
                }
                case 3: {
                    BankAccount a = findAccount();
                    if (a != null) a.withdraw(readDouble("Withdrawal amount: "));
                    break;
                }
                case 4: {
                    BankAccount a = findAccount();
                    if (a != null) System.out.printf("Balance: ₹%.2f%n", a.checkBalance());
                    break;
                }
                case 5: {
                    BankAccount a = findAccount();
                    if (a != null) a.showTransactionHistory();
                    break;
                }
                case 6:
                    if (accounts.isEmpty()) System.out.println("No accounts created.");
                    for (BankAccount a : accounts.values()) a.displayAccountDetails();
                    break;
                case 7: running = false; System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice.");
            }
        }
        input.close();
    }

    private static void createAccount() {
        System.out.print("Account number: ");
        String number = input.nextLine().trim();
        if (number.isEmpty() || accounts.containsKey(number)) {
            System.out.println("Invalid or duplicate account number.");
            return;
        }
        System.out.print("Account holder name: ");
        String holder = input.nextLine().trim();
        int type = readInt("1. Savings  2. Current: ");
        double opening = readDouble("Opening balance: ");
        try {
            BankAccount account;
            if (type == 1) {
                double minimum = readDouble("Minimum balance: ");
                account = new SavingsAccount(number, holder, opening, minimum);
            } else if (type == 2) {
                double limit = readDouble("Overdraft limit: ");
                account = new CurrentAccount(number, holder, opening, limit);
            } else {
                System.out.println("Invalid account type.");
                return;
            }
            accounts.put(number, account);
            System.out.println("Account created!");
            account.displayAccountDetails();
        } catch (IllegalArgumentException e) {
            System.out.println("Account creation failed: " + e.getMessage());
        }
    }

    private static BankAccount findAccount() {
        System.out.print("Account number: ");
        BankAccount account = accounts.get(input.nextLine().trim());
        if (account == null) System.out.println("Account not found.");
        return account;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(input.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid whole number."); }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(input.nextLine().trim());
                if (Double.isFinite(value)) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a valid amount.");
        }
    }
}
