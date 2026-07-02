
public class BankBranch {

    BankAccount[] accounts;
    int count; // tracks how many accounts are actually filled

    BankBranch(int capacity) {
        accounts = new BankAccount[capacity];
        count = 0;
    }

    void openAccount(BankAccount acc) {
        // if branch is full, reject and print message
        // else, add to array and increment count
        if (count>=accounts.length)
        {
            System.out.println("Branch is full");
            return;
        }
            accounts[count]=acc;
            count++;
    
    }

    void searchByAccountNumber(String accNo) {
        for (int i = 0; i < count; i++) {
        if (accounts[i].accountNumber.equals(accNo)) {
            System.out.println("Account found:");
            accounts[i].printStatement();
            return; // stop searching once found
        }
    }
    System.out.println("Account not found: " + accNo);
    }

    void listAllAccounts() {
        for(int i=0;i<count;i++)
            
            {
                accounts[i].printStatement();
            }
    }

    double totalDeposits() {
        double s=0;
        for(int i=0;i<count;i++)
        {
            s += accounts[i].balance;
        }
        return s;
    }

    void findVIPCustomer() {
        // loop and track which account has the highest balance
        // print that account's statement
        int max=0;
        for(int i=1;i<count;i++)
        {
            if(accounts[max].balance<accounts[i].balance) max = i;
        }
        System.out.println("VIP customer :");
        accounts[max].printStatement();
    }
    void closeAccount(String accNo)
    {
        int del=0;
        for (int j = 0; j < count; j++) {
        if (accounts[j].accountNumber.equals(accNo)) {
            del = j;
            for(int i = del;i<count-1;i++)
        {
            accounts[i] = accounts[i+1];
        }
        accounts[count-1]=null;
        count--;
        System.out.println("Account successfully closed");
        return;
        }
    }
    System.out.println("Account not found");
    }

    public static void main(String[] args) {
        BankBranch branch = new BankBranch(5);

        branch.openAccount(new BankAccount("Zoya", "ZB001", 5000));
        branch.openAccount(new BankAccount("Rashda", "RA800", 10000));
        branch.openAccount(new BankAccount("Amit", "AM502", 3000));
        
        branch.listAllAccounts();
        branch.searchByAccountNumber("RA800");
        branch.searchByAccountNumber("XX999"); // should fail gracefully

        System.out.println("Total deposits: " + branch.totalDeposits());
        branch.findVIPCustomer();

        branch.closeAccount("AM502");
        branch.listAllAccounts();
    }
}