public class CurrentAccount extends BankAccount {
    private final double overdraftLimit;

    public CurrentAccount(String number, String holder, double openingBalance, double overdraftLimit) {
        super(number, holder, openingBalance);
        if (overdraftLimit < 0)
            throw new IllegalArgumentException("Overdraft limit cannot be negative.");
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > checkBalance() + overdraftLimit) {
            System.out.println("Withdrawal denied. Overdraft limit exceeded.");
            return false;
        }
        if (amount > checkBalance()) {
            System.out.println("This educational version does not allow a negative balance.");
            return false;
        }
        return super.withdraw(amount);
    }

    @Override
    public String getAccountType() { return "Current Account"; }
}
