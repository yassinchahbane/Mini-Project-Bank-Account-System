package Bank;

import Bank.exceptions.InsufficientFundsException;
import Bank.exceptions.InvalidAmountException;
import Bank.exceptions.NotMainAccountException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Account extends BankAccount {
    private static int accountIdCounter = 0;
    private Type type;

    public Account() {
        this.id = ++accountIdCounter;
        this.balance = 0;
        this.type = Type.Savings;
        this.isMain = false;
        this.transactionHistory = new ArrayList<>();
    }

    public Account(int balance, Type type, boolean isMain) {
        this.id = ++accountIdCounter;
        this.balance = balance;
        this.type = type;
        this.isMain = isMain;
        this.transactionHistory = new ArrayList<>();
    }

    @Override
    public String getAccountType() {
        return type.toString();
    }

    @Override
    public void deposit(int amount) throws InvalidAmountException, NotMainAccountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be positive");
        }

        if (!this.isMain) {
            throw new NotMainAccountException("This account is not the main account");
        }

        balance += amount;
        Transaction depositTransaction = new Transaction(
                TransactionType.DEPOSIT,
                amount,
                LocalDate.now(),
                this.id,
                this.balance
        );
        addTransaction(depositTransaction);
    }

    @Override
    public void withdraw(int amount) throws InvalidAmountException, InsufficientFundsException, NotMainAccountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be positive");
        }

        if (!this.isMain) {
            throw new NotMainAccountException("This account is not the main account");
        }

        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds for withdrawal");
        }

        balance -= amount;
        Transaction withdrawTransaction = new Transaction(
                TransactionType.WITHDRAWAL,
                amount,
                LocalDate.now(),
                this.id,
                this.balance
        );
        addTransaction(withdrawTransaction);
    }

    @Override
    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }
}