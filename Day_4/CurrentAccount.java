public class CurrentAccount extends BankAccount {

    double overdraftLimit;

    CurrentAccount(String name, String accNo, double initialDeposit, double overdraftLimit) {
        super(name, accNo, initialDeposit);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    void withdraw(double amount) {
        // can withdraw beyond balance, but not beyond (balance + overdraftLimit)
        // if it exceeds that, print "Overdraft limit exceeded"
        // otherwise withdraw and log it
        if(amount > balance + overdraftLimit)
        {
            System.out.println("Overdraft limit exceeded.");
            return;
        }
        balance -= amount;
        transactionHistory.add("Amount withdrawn : "+amount+ " Balance : "+balance);
    }

    @Override
    void printStatement() {
        // call super.printStatement() first
        // then also print overdraft limit and how much of it is used
        super.printStatement();
        double overdraft = balance < 0 ? Math.abs(balance): 0;
        System.out.println("Overdraft limit: ₹" + overdraftLimit + " | Used: ₹" + overdraft);
        
    }
}
