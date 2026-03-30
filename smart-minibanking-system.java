Conversation opened. 1 read message.

Skip to content
Using Mahatma Education Society Mail with screen readers
in:sent 

43 of 94
(no subject)

1801 - SHRUTI SHELAR <shrutis25aiml@student.mes.ac.in>
Wed, Dec 24, 2025, 2:09 PM
to anushree25aiml

import java.util.*;

// BankAccount class
class BankAccount {
    String accountHolder;
    int accountNumber;
    double balance;

    BankAccount(String name, int number, double initialBalance) {
        this.accountHolder = name;
        this.accountNumber = number;
        this.balance = initialBalance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        if(amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    void displayBalance() {
        System.out.println("Account: " + accountNumber + 
                           " | Holder: " + accountHolder + 
                           " | Balance: " + balance);
    }
}

// Main BankingSystem class
public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<BankAccount> accounts = new ArrayList<>();

        while(true) {
            System.out.println("\n--- Banking System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Enter account number: ");
                    int accNo = sc.nextInt();
                    accounts.add(new BankAccount(name, accNo, 0));
                    System.out.println("Account created successfully!");
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    accNo = sc.nextInt();
                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();
                    for(BankAccount acc : accounts) {
                        if(acc.accountNumber == accNo) acc.deposit(amt);
                    }
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    accNo = sc.nextInt();
                    System.out.print("Enter amount: ");
                    amt = sc.nextDouble();
                    for(BankAccount acc : accounts) {
                        if(acc.accountNumber == accNo) acc.withdraw(amt);
                    }
                    break;

                case 4:
                    System.out.print("Enter account number: ");
                    accNo = sc.nextInt();
                    for(BankAccount acc : accounts) {
                        if(acc.accountNumber == accNo) acc.displayBalance();
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using Banking System!");
                    System.exit(0);
            }
        }
    }
}
