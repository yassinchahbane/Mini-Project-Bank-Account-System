package Bank;

import java.util.ArrayList;
import java.util.List;

public abstract class BankAccount implements BankOperations {
    protected int id;
    protected int balance;
    protected List<Transaction> transactionHistory;
    protected boolean isMain;

    public abstract String getAccountType();

    public void addTransaction(Transaction transaction) {
        if (transactionHistory == null) {
            transactionHistory = new ArrayList<>();
        }
        transactionHistory.add(transaction);
    }

    public void showAllTransactions() {
        if (transactionHistory != null) {
            for (Transaction transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
    }

    public int getId() { return id; }
    public boolean isMain() { return isMain; }
    public void setMain(boolean main) { isMain = main; }

    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactionHistory);
    }
}