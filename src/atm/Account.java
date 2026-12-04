package atm;

public abstract class Account {
    private String accountNumber;
    private double balance;
    private String pin;
    private int failedAttempts;

    public Account(String accountNumber, double balance, String pin) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.pin = pin;
        this.failedAttempts = 0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isLocked() {
        return failedAttempts >= 3;
    }

    public boolean checkPin(String attempt) {
        if (isLocked()) {
            return false;
        }
        if (pin.equals(attempt)) {
            failedAttempts = 0;
            return true;
        }
        failedAttempts++;
        return false;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public abstract String accountType();
}