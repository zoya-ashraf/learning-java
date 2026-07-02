
public class BankAccount {

    String accountHolder;
    String accountNumber;
    double balance;

    BankAccount(String name, String accNo, double initialDeposit) {
        accountHolder = name;
        accountNumber = accNo;
        balance = initialDeposit;
    }

    void deposit(double amount) {
        if(accountNumber != null)
        {
            balance += amount;
            System.out.println("Amount successfully added.");
            printStatement();
        }
        else
        {
            System.out.println("please make an account first to make deposit.");
            printStatement();
        }
    }

    void withdraw(double amount) {
        if(amount<=balance)
        {
            balance -= amount;
            System.out.println("Amount successfully withdrawn.");
            printStatement();
        }
        else
        {
            System.out.println("insufficient funds");
            printStatement();
        }
    }

    void printStatement() {
        System.out.println("Name : "+accountHolder+"\t"+"Balance : "+balance+"\t"+"Account number : "+accountNumber+"\n");
    }

    static void transfer(BankAccount from, BankAccount to, double amount)
    {
        if(amount > from.balance)
        {
            System.out.println("insufficient funds");
        }
        from.balance -= amount;
        to.balance += amount;
        from.printStatement();
        to.printStatement();
        
    }

    public static void main(String[] args) {

        BankAccount acc1 = new BankAccount("Zoya", "ZB001", 5000);
        acc1.deposit(2000);
        acc1.withdraw(1500);
        acc1.withdraw(10000);
        BankAccount acc2 = new BankAccount("Rashda", "RA800", 10000);
        transfer(acc2,acc1,1500);
}
}