package Bank;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private int id;
    private List<BankAccount> accounts;
    private static int idCounter = 0;

    Customer(String name) {
        this.name = name;
        this.id = ++idCounter;
        this.accounts = new ArrayList<>();

        // Create main account
        Account mainAccount = new Account();
        mainAccount.setMain(true);
        accounts.add(mainAccount);
    }

    public void createNewAccount() {
        Account newAccount = new Account();
        accounts.add(newAccount);
        System.out.println("New account created with ID: " + newAccount.getId());
    }

    public void createLoanAccount(int loanAmount, double interestRate) {
        LoanAccount loanAccount = new LoanAccount(loanAmount, interestRate);
        accounts.add(loanAccount);
        System.out.println("Loan account created with ID: " + loanAccount.getId());
    }

    public List<BankAccount> getAllAccounts() {
        return new ArrayList<>(accounts);
    }

    public void switchMainAccount(int accountId) {
        BankAccount newMainAccount = null;

        // Find the account and validate it's not a loan account
        for (BankAccount account : accounts) {
            if (account.getId() == accountId) {
                if (account instanceof LoanAccount) {
                    System.out.println("Cannot set loan account as main account");
                    return;
                }
                newMainAccount = account;
                break;
            }
        }

        if (newMainAccount == null) {
            System.out.println("Account not found");
            return;
        }

        // Set all accounts to non-main first
        for (BankAccount account : accounts) {
            account.setMain(false);
        }

        // Set the selected account as main
        newMainAccount.setMain(true);
        System.out.println("Account #" + accountId + " is now the main account");
    }

    public BankAccount getMainAccount() {
        for (BankAccount account : accounts) {
            if (account.isMain()) {
                return account;
            }
        }
        return null;
    }

    public BankAccount getAccountById(int accountId) {
        for (BankAccount account : accounts) {
            if (account.getId() == accountId) {
                return account;
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }
}