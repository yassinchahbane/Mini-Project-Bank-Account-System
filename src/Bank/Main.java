package Bank;

import Bank.exceptions.InsufficientFundsException;
import Bank.exceptions.InvalidAmountException;
import Bank.exceptions.NotMainAccountException;

import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      System.out.print("Enter bank name: ");
      String bankName = sc.nextLine();
      Bank bank = new Bank(bankName);

      System.out.println("=== WELCOME TO " + bankName + " ===");

      Customer currentCustomer = null;
      boolean running = true;

      while (running) {
         if (currentCustomer == null) {
            // No customer selected - show main menu
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Create New Customer");
            System.out.println("2. Select Existing Customer");
            System.out.println("3. View All Customers");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int mainChoice = getIntInput(sc);

            switch (mainChoice) {
               case 1: // Create New Customer
                  System.out.print("Enter customer name: ");
                  sc.nextLine(); // Clear buffer
                  String name = sc.nextLine();
                  bank.addCustomer(name);
                  Customer newCustomer = bank.getCustomers().get(bank.getCustomers().size() - 1);
                  currentCustomer = newCustomer;
                  System.out.println("Customer created successfully! ID: " + newCustomer.getId());
                  break;

               case 2: // Select Existing Customer
                  if (bank.getCustomers().isEmpty()) {
                     System.out.println("No customers available. Please create a customer first.");
                     break;
                  }
                  System.out.println("Available customers:");
                  for (Customer customer : bank.getCustomers()) {
                     System.out.println(customer.getId() + ". " + customer.getName());
                  }
                  System.out.print("Enter customer ID: ");
                  int customerId = getIntInput(sc);
                  currentCustomer = bank.findCustomerById(customerId);
                  if (currentCustomer != null) {
                     System.out.println("Welcome, " + currentCustomer.getName() + "!");
                  } else {
                     System.out.println("Customer not found.");
                  }
                  break;

               case 3: // View All Customers
                  if (bank.getCustomers().isEmpty()) {
                     System.out.println("No customers available.");
                  } else {
                     System.out.println("=== ALL CUSTOMERS ===");
                     for (Customer customer : bank.getCustomers()) {
                        System.out.println("ID: " + customer.getId() +
                                " | Name: " + customer.getName());
                     }
                  }
                  break;

               case 0: // Exit
                  running = false;
                  System.out.println("Thank you for banking with us!");
                  break;

               default:
                  System.out.println("Invalid option.");
            }
         } else {
            // Customer is selected - show banking menu
            System.out.println("\n=== " + currentCustomer.getName() + "'s Banking Menu ===");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Create New Account");
            System.out.println("5. Create Loan Account");
            System.out.println("6. Switch Main Account");
            System.out.println("7. Transfer Money");
            System.out.println("8. View Transaction History");
            System.out.println("9. View Account Info");
            System.out.println("10. Logout");
            System.out.print("Choose an option: ");

            int choice = getIntInput(sc);

            switch (choice) {
               case 1: // Deposit
                  System.out.print("Enter amount to deposit: ");
                  int depositAmount = getIntInput(sc);
                  try {
                     currentCustomer.getMainAccount().deposit(depositAmount);
                     System.out.println("Deposited: $" + depositAmount);
                  } catch (InvalidAmountException | NotMainAccountException e) {
                     System.out.println("Deposit failed: " + e.getMessage());
                  }
                  break;

               case 2: // Withdraw
                  System.out.print("Enter amount to withdraw: ");
                  int withdrawAmount = getIntInput(sc);
                  try {
                     currentCustomer.getMainAccount().withdraw(withdrawAmount);
                     System.out.println("Withdrawn: $" + withdrawAmount);
                  } catch (InvalidAmountException | InsufficientFundsException | NotMainAccountException e) {
                     System.out.println("Withdrawal failed: " + e.getMessage());
                  }
                  break;

               case 3: // Check Balance
                  BankAccount mainAccount = currentCustomer.getMainAccount();
                  if (mainAccount != null) {
                     System.out.println("Main account balance: $" + mainAccount.getBalance());
                  }
                  break;

               case 4: // Create New Account
                  currentCustomer.createNewAccount();
                  BankAccount newAccount = currentCustomer.getAllAccounts().get(
                          currentCustomer.getAllAccounts().size() - 1);
                  bank.addAccount(newAccount);
                  break;

               case 5: // Create Loan Account
                  System.out.print("Enter loan amount: ");
                  int loanAmount = getIntInput(sc);
                  System.out.print("Enter interest rate (e.g., 0.05 for 5%): ");
                  double interestRate = sc.nextDouble();
                  currentCustomer.createLoanAccount(loanAmount, interestRate);
                  BankAccount loanAccount = currentCustomer.getAllAccounts().get(
                          currentCustomer.getAllAccounts().size() - 1);
                  bank.addAccount(loanAccount);
                  break;

               case 6: // Switch Main Account
                  System.out.println("Your accounts:");
                  for (BankAccount account : currentCustomer.getAllAccounts()) {
                     System.out.println("ID: " + account.getId() +
                             " | Type: " + account.getAccountType() +
                             " | Balance: $" + account.getBalance());
                  }
                  System.out.print("Enter account ID to set as main: ");
                  int accountId = getIntInput(sc);
                  currentCustomer.switchMainAccount(accountId);
                  break;

               case 7: // Transfer Money
                  System.out.print("Enter recipient account ID: ");
                  int toAccountId = getIntInput(sc);
                  System.out.print("Enter transfer amount: ");
                  int transferAmount = getIntInput(sc);
                  bank.transfer(currentCustomer.getMainAccount().getId(), toAccountId, transferAmount);
                  break;

               case 8: // View Transaction History
                  System.out.println("=== Transaction History ===");
                  for (BankAccount account : currentCustomer.getAllAccounts()) {
                     System.out.println("--- Account #" + account.getId() + " (" + account.getAccountType() + ") ---");
                     account.showAllTransactions();
                  }
                  break;

               case 9: // View Account Info
                  System.out.println("Your accounts:");
                  for (BankAccount account : currentCustomer.getAllAccounts()) {
                     bank.displayAccountInfo(account.getId());
                     System.out.println("-----------");
                  }
                  break;

               case 10: // Logout
                  currentCustomer = null;
                  System.out.println("Logged out successfully.");
                  break;

               default:
                  System.out.println("Invalid option.");
            }
         }
      }

      sc.close();
   }

   private static int getIntInput(Scanner sc) {
      while (!sc.hasNextInt()) {
         System.out.println("Please enter a valid number!");
         sc.next(); // Clear invalid input
      }
      return sc.nextInt();
   }
}