package atm;

import java.util.*;

public class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {
        accounts.add(account);
    }
    public Account findAccount(String accountNumber) {
        for (int i = 0; i < accounts.size(); i++) {
            Account current = accounts.get(i);
            if (current.getAccountNumber().equals(accountNumber)) {
                return current;
            }
        }
        return null;
    }
    public Account login(String accountNumber, String pin) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            return null;
        }
        if (account.checkPin(pin)) {
            return account;
        }
        return null;
    }
}