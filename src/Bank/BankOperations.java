package Bank;

import Bank.exceptions.InsufficientFundsException;
import Bank.exceptions.InvalidAmountException;
import Bank.exceptions.NotMainAccountException;

public interface BankOperations {
    void deposit(int amount) throws InvalidAmountException, NotMainAccountException;
    void withdraw(int amount) throws InvalidAmountException, InsufficientFundsException, NotMainAccountException;
    int getBalance();
}