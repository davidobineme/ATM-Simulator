package atm;

import java.util.Scanner;

public class AtmApp {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.addAccount(new SavingsAccount("1001", 500.00, "1234"));
        bank.addAccount(new CheckingAccount("2001", 250.00, "4321"));

        Scanner scanner = new Scanner(System.in);
        System.out.println(" Welcome to the ATM ");

        System.out.print("Enter account number: ");
        String number = scanner.nextLine();
        System.out.print("PIN: ");
        String pin = scanner.nextLine();

        Account account = bank.login(number, pin);
        if (account == null) {
            System.out.println("Login failed.");
            scanner.close();
            return;
        }

        System.out.println("Welcome! You have a " + account.accountType() + " account.");

                boolean running = true;

        while (running) {

            System.out.println("\n ATM MENU ");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Logout");
            System.out.print("\n Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.printf(
                            "Current Balance: $%.2f%n",
                            account.getBalance());
                    break;
                case "2":
                    System.out.print("Enter deposit amount: $");
                    try {
                        double depositAmount = Double.parseDouble(scanner.nextLine());
                        if (account.deposit(depositAmount)) {
                            System.out.printf(
                                    "Deposit successful! New balance: $%.2f%n",
                                    account.getBalance());
                        } else {
                            System.out.println(
                                    "Invalid deposit amount.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                    }
                    break;
                case "3":
                    System.out.print("Enter withdrawal amount: $");
                    try {
                        double withdrawalAmount = Double.parseDouble(scanner.nextLine());
                        if (account.withdraw(withdrawalAmount)) {
                            System.out.printf(
                                    "Withdrawal successful! New balance: $%.2f%n",
                                    account.getBalance());
                        } else {
                            System.out.println(
                                    "Withdrawal failed. Check your balance and amount.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                    }
                    break;
                case "4":
                    System.out.println("Thank you for using our ATM.");
                    running = false;
                    break;
                default:
                    System.out.println(
                            "Invalid selection. Please choose 1-4.");
            }
        }
        
        scanner.close();
    }
}