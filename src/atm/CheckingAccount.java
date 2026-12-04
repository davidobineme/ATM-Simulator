package atm;

public class CheckingAccount extends Account {
    private double fee = 1.50;
    public CheckingAccount(String accountNumber, double balance, String pin) {
        super(accountNumber, balance, pin);
    }
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;   
        }
        return super.withdraw(amount + fee);
    }
    @Override
    public String accountType() {
        return "Checking";
    }
}