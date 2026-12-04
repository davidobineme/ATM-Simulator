
package atm;

public class AccountTest {

    public static void main(String[] args) {
        testDeposit();
        testWithdraw();
        testPinLock();
        testCheckingWithdrawal();
        testAccountTypes();
        System.out.println("\nAll Account tests completed.");
    }

    private static void testDeposit() {
        Account account = new SavingsAccount("1001", 500.00, "1234");

        System.out.println("Testing deposit...");

        assertTest(account.deposit(100.00), "Valid deposit should succeed");
        assertTest(account.getBalance() == 600.00, "Balance should become $600");

        assertTest(!account.deposit(-50.00), "Negative deposit should fail");
        assertTest(!account.deposit(0), "Zero deposit should fail");
    }

    private static void testWithdraw() {
        Account account = new SavingsAccount("1002", 500.00, "1234");

        System.out.println("Testing withdrawal...");

        assertTest(account.withdraw(100.00), "Valid withdrawal should succeed");
        assertTest(account.getBalance() == 400.00, "Balance should become $400");

        assertTest(!account.withdraw(600.00), "Withdrawal above balance should fail");
        assertTest(!account.withdraw(-20.00), "Negative withdrawal should fail");
    }

    private static void testPinLock() {
        Account account = new SavingsAccount("1003", 500.00, "1234");

        System.out.println("Testing PIN security...");

        assertTest(!account.checkPin("0000"), "First incorrect PIN should fail");
        assertTest(!account.checkPin("0000"), "Second incorrect PIN should fail");
        assertTest(!account.checkPin("0000"), "Third incorrect PIN should fail");

        assertTest(account.isLocked(), "Account should lock after three failed attempts");
        assertTest(!account.checkPin("1234"), "Locked account should reject correct PIN");
    }

    private static void assertTest(boolean condition, String message) {
        if (condition) {
            System.out.println("[PASS] " + message);
        } else {
            System.out.println("[FAIL] " + message);
        }
    }

    private static void testCheckingWithdrawal() {
        CheckingAccount account =
                new CheckingAccount("2001", 250.00, "4321");

        System.out.println("\nTesting checking account...");

        assertTest(account.withdraw(20.00),
                "Valid checking withdrawal should succeed");

        assertTest(account.getBalance() == 228.50,
                "Checking withdrawal should deduct $20 plus $1.50 fee");

        assertTest(!account.withdraw(300.00),
                "Withdrawal exceeding available balance should fail");

        assertTest(!account.withdraw(0),
                "Zero withdrawal should fail");

        assertTest(account.getBalance() == 228.50,
                "Failed withdrawal should not change balance");
    }

    private static void testAccountTypes() {
        Account savings =
                new SavingsAccount("1001", 500.00, "1234");

        Account checking =
                new CheckingAccount("2001", 250.00, "4321");

        System.out.println("\nTesting account types...");

        assertTest(savings.accountType().equals("Savings"),
                "Savings account should identify itself correctly");

        assertTest(checking.accountType().equals("Checking"),
                "Checking account should identify itself correctly");
    }

}
