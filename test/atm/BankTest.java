
package atm;

public class BankTest {

    public static void main(String[] args) {
        testBankLogin();
        testBankAccountLockout();

        System.out.println("\nAll Bank tests completed.");
    }
    private static void testBankLogin() {
        Bank bank = new Bank();
        SavingsAccount savings =
                new SavingsAccount("1001", 500.00, "1234");
        CheckingAccount checking =
                new CheckingAccount("2001", 250.00, "4321");
        bank.addAccount(savings);
        bank.addAccount(checking);
        System.out.println("Testing bank login...");

        assertTest(bank.login("1001", "1234") == savings,
                "Correct savings credentials should allow login");
        assertTest(bank.login("2001", "4321") == checking,
                "Correct checking credentials should allow login");
        assertTest(bank.login("1001", "9999") == null,
                "Incorrect PIN should reject login");
        assertTest(bank.login("9999", "1234") == null,
                "Unknown account number should reject login");
    }

    private static void testBankAccountLockout() {
        Bank bank = new Bank();
        SavingsAccount account =
                new SavingsAccount("3001", 500.00, "5678");
        bank.addAccount(account);
        System.out.println("\nTesting bank account lockout...");
        
        assertTest(bank.login("3001", "0000") == null,
                "First incorrect login should fail");
        assertTest(bank.login("3001", "0000") == null,
                "Second incorrect login should fail");
        assertTest(bank.login("3001", "0000") == null,
                "Third incorrect login should fail");
        assertTest(account.isLocked(),
                "Account should lock after three failed logins");
        assertTest(bank.login("3001", "5678") == null,
                "Locked account should reject correct PIN");
    }

    private static void assertTest(boolean condition, String message) {
        if (condition) {
            System.out.println("[PASS] " + message);
        } else {
            System.out.println("[FAIL] " + message);
        }
    }
}
