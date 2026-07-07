
public class Day4Main {
    public static void main(String[] args) {

        // create one of each type
        SavingsAccount savings = new SavingsAccount("Zoya", "ZB001", 5000, 3.5);
        CurrentAccount current = new CurrentAccount("Rashda", "RA800", 2000, 5000);

        // treat both as BankAccount — polymorphism in action
        BankAccount[] accounts = { savings, current };

        // deposit into both using the parent type
        for (BankAccount acc : accounts) {
            acc.deposit(1000);
            acc.printStatement(); // each prints differently — that's polymorphism
        }

        // savings — try going below minimum balance
        savings.withdraw(5500);  // should fail
        savings.withdraw(3000);  // should work
        savings.applyInterest();
        savings.printHistory();

        // current — use the overdraft
        current.withdraw(6000);  // uses overdraft
        current.withdraw(2000);  // should exceed limit
        current.printHistory();
    }
}