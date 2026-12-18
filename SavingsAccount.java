public class SavingsAccount extends BankAccount {
    private final double minimumBalance;

    public SavingsAccount(String number, String holder, double openingBalance, double minimumBalance) {
        super(number, holder, openingBalance);
        if (minimumBalance < 0 || openingBalance < minimumBalance)
            throw new IllegalArgumentException("Opening balance must meet the minimum balance.");
        this.minimumBalance = minimumBalance;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return false;
        }
        if (checkBalance() - amount < minimumBalance) {
            System.out.printf("Withdrawal denied. Minimum balance is ₹%.2f.%n", minimumBalance);
            return false;
        }
        return super.withdraw(amount);
    }

    @Override
    public String getAccountType() { return "Savings Account"; }
}
