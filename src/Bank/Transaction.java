package Bank;

import java.time.LocalDate;

public class Transaction {
    private int transactionId;
    private TransactionType type;
    private int amount;
    private LocalDate timeofTransaction;
    private int accountId;
    private int balanceAfterTransaction;
    private static int transactionIdCounter = 0;

    public Transaction(TransactionType type, int amount, LocalDate timeofTransaction,
                       int accountId, int balanceAfterTransaction) {
        this.transactionId = ++transactionIdCounter;
        this.type = type;
        this.amount = amount;
        this.timeofTransaction = timeofTransaction;
        this.accountId = accountId;
        this.balanceAfterTransaction = balanceAfterTransaction;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "ID=" + transactionId +
                ", Type=" + type +
                ", Amount=" + amount +
                ", Date=" + timeofTransaction +
                ", Account=" + accountId +
                ", BalanceAfter=" + balanceAfterTransaction +
                '}';
    }

    // Getters
    public int getTransactionId() { return transactionId; }
    public TransactionType getType() { return type; }
    public int getAmount() { return amount; }
    public LocalDate getTimeOfTransaction() { return timeofTransaction; }
    public int getAccountId() { return accountId; }
    public int getBalanceAfterTransaction() { return balanceAfterTransaction; }
}