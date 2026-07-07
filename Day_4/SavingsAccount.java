public class SavingsAccount extends BankAccount {

    double interestRate;

    SavingsAccount(String name, String accNo, double initialDeposit, double interestRate) {
        super(name, accNo, initialDeposit); // calls BankAccount's constructor
        this.interestRate = interestRate;
    }

    @Override
    void withdraw(double amount) {
        // cannot withdraw if balance - amount would go below ₹1000
        // if it would, print "Minimum balance of ₹1000 must be maintained"
        // otherwise withdraw normally and log it
        if(balance -amount <1000)
        {
            System.out.println("Minimum balance of ₹1000 must be maintained");
            return;
        }
        balance = balance - amount;
        transactionHistory.add("Amount withdrawn : "+amount + " Balance : "+balance);
    }

    void applyInterest() {
        // calculate interest: balance * interestRate / 100
        // add it to balance
        // log it in transactionHistory
        // print confirmation
        double interest = (balance * interestRate)/100;
        balance += interest;
        transactionHistory.add("Interest added to balance."+" |Balance : "+balance);
        System.out.println("Interest : "+interest+" |Interest Rate : "+interestRate);
    }

    @Override
    void printStatement() {
        // call super.printStatement() first
        // then also print the interest rate
        super.printStatement();
        System.out.println("Interest rate : "+ interestRate);
    }
}