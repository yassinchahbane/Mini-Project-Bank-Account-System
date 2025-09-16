package Bank;

import Bank.exceptions.InvalidAmountException;

import java.time.LocalDate;
import java.util.ArrayList;

public class LoanAccount extends BankAccount {
    private static int loanAccountIdCounter = 0;
    private int loanAmount;
    private double interestRate;

    public LoanAccount(int loanAmount, double interestRate) {
        this.id = ++loanAccountIdCounter;
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.balance = -loanAmount; // Negative balance for loan
        this.transactionHistory = new ArrayList<>();
        this.isMain = false;
    }

    @Override
    public String getAccountType() {
        return "Loan";
    }

    @Override
    public void deposit(int amount) throws InvalidAmountException {
        // For loan account, deposit means repaying loan
        if (amount <= 0) {
            throw new InvalidAmountException("Payment amount must be positive");
        }

        balance += amount; // Reducing negative balance
        Transaction paymentTransaction = new Transaction(
                TransactionType.LOAN_PAYMENT,
                amount,
                LocalDate.now(),
                this.id,
                this.balance
        );
        addTransaction(paymentTransaction);
    }

    @Override
    public void withdraw(int amount) throws InvalidAmountException {
        throw new InvalidAmountException("Cannot withdraw from loan account");
    }

    @Override
    public int getBalance() {
        return balance;
    }

    public double calculateInterest() {
        return Math.abs(balance) * interestRate;
    }

    public int getLoanAmount() {
        return loanAmount;
    }

    public double getInterestRate() {
        return interestRate;
    }
}