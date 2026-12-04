package atm;

public class SavingsAccount extends Account {
    public SavingsAccount(String accountNumber, double balance, String pin) {
        super(accountNumber, balance, pin);
    }
    public void addInterest(double rate) {
        deposit(getBalance() * rate);
    }
    @Override
    public String accountType() {
        return "Savings";
    }
}