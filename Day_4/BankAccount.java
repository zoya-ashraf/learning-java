import java.util.ArrayList;

public class BankAccount {

    String accountHolder;
    String accountNumber;
    double balance;
    ArrayList<String> transactionHistory;  

    BankAccount(String name, String accNo, double initialDeposit) {
        accountHolder = name;
        accountNumber = accNo;
        balance = initialDeposit;
        transactionHistory = new ArrayList<>();
        transactionHistory.add("Account opened with ₹" + initialDeposit);
    }

    void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited ₹" + amount + " | Balance: ₹" + balance);
        System.out.println("Deposit successful.");
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds. Balance: ₹" + balance);
        } else {
            balance -= amount;
            transactionHistory.add("Withdrew ₹" + amount + " | Balance: ₹" + balance);
            System.out.println("Withdrawal successful.");
        }
    }

    void printStatement() {
        System.out.println("Name: " + accountHolder +
                           " | Balance: ₹" + balance +
                           " | Account: " + accountNumber);
    }

    void printHistory() {
        System.out.println("--- Transaction History: " + accountHolder + " ---");
        for (String entry : transactionHistory) {  
            System.out.println(entry);
        }
    }
}