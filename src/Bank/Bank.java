package Bank;

import Bank.exceptions.*;
import java.util.ArrayList;
import java.util.List;

public class Bank {
    String bankName;
    private List<Customer> customers;
    private List<BankAccount> accounts;

    public Bank(String bankName) {
        this.bankName = bankName;
        customers = new ArrayList<>();
        accounts = new ArrayList<>();
    }

    public void addCustomer(String name) {
        Customer newCustomer = new Customer(name);
        customers.add(newCustomer);
        accounts.add(newCustomer.getMainAccount()); // Add main account to bank
    }

    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    public boolean transfer(int fromAccountId, int toAccountId, int amount) {
        try {
            BankAccount fromAccount = findAccountById(fromAccountId);
            BankAccount toAccount = findAccountById(toAccountId);

            if (fromAccount == null) {
                throw new AccountNotFoundException("Sender account #" + fromAccountId + " not found");
            }
            if (toAccount == null) {
                throw new AccountNotFoundException("Recipient account #" + toAccountId + " not found");
            }
            if (!fromAccount.isMain()) {
                throw new NotMainAccountException("Only main account can perform transfers");
            }
            if (amount <= 0) {
                throw new InvalidAmountException("Transfer amount must be positive");
            }
            if (fromAccount.getBalance() < amount) {
                throw new InsufficientFundsException("Insufficient funds for transfer");
            }

            // Perform transfer using polymorphism
            fromAccount.withdraw(amount);
            toAccount.deposit(amount);

            System.out.println("Transfer successful: $" + amount +
                    " from account #" + fromAccountId +
                    " to account #" + toAccountId);
            return true;

        } catch (Exception e) {
            System.out.println("Transfer failed: " + e.getMessage());
            return false;
        }
    }

    public BankAccount findAccountById(int accountId) {
        for (BankAccount account : accounts) {
            if (account.getId() == accountId) {
                return account;
            }
        }
        return null;
    }

    public Customer findCustomerById(int customerId) {
        for (Customer customer : customers) {
            if (customer.getId() == customerId) {
                return customer;
            }
        }
        return null;
    }

    public void displayAccountInfo(int accountId) {
        BankAccount account = findAccountById(accountId);
        if (account != null) {
            System.out.println("Account ID: " + account.getId());
            System.out.println("Type: " + account.getAccountType()); // Polymorphism
            System.out.println("Balance: $" + account.getBalance());
            System.out.println("Is Main: " + account.isMain());
        } else {
            System.out.println("Account not found");
        }
    }

    public List<Customer> getCustomers() {
        return new ArrayList<>(customers);
    }

    public List<BankAccount> getAccounts() {
        return new ArrayList<>(accounts);
    }
}