# ATM Simulator

## Project Overview

This is a Java-based ATM simulator that allows users to log in, check their balance, deposit money, and withdraw money. The project demonstrates object-oriented programming concepts through different types of bank accounts.

## Features

- Account login using an account number and PIN.
- Check account balance.
- Deposit and withdraw money.
- Validate transaction amounts.
- Lock accounts after three incorrect PIN attempts.
- Support savings and checking accounts.
- Apply a $1.50 withdrawal fee to checking accounts.
- Calculate interest on savings accounts.

## OOP Concepts

- **Encapsulation:** Account information is stored in private variables and accessed through public methods.
- **Abstraction:** The abstract `Account` class defines common account behavior.
- **Inheritance:** `SavingsAccount` and `CheckingAccount` extend `Account`.
- **Polymorphism:** The checking account overrides the withdrawal method to apply its transaction fee.

## Project Structure

- `Account.java` – Parent account class.
- `SavingsAccount.java` – Savings account and interest calculation.
- `CheckingAccount.java` – Checking account and withdrawal fee.
- `Bank.java` – Account management and login.
- `AtmApp.java` – Main ATM application and transaction menu.
- `AccountTest.java` – Tests account functionality.
- `BankTest.java` – Tests bank login and authentication.

## Testing

I created separate test classes for the account and bank functionality. All current tests passed, including transaction validation, checking account fees, login authentication, and account lockout.