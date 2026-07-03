import java.util.ArrayList;
import java.util.HashMap;

public class BankBranch {

    HashMap<String, BankAccount> accountMap;  
    ArrayList<BankAccount> accountList;        

    BankBranch() {
        accountMap = new HashMap<>();
        accountList = new ArrayList<>();
    }

    void openAccount(BankAccount acc) {
       if(accountMap.containsKey(acc.accountNumber)){ 
        System.out.println("Account already exists");
        return;
      }
      accountMap.put(acc.accountNumber, acc);
      accountList.add(acc);
    }

    void closeAccount(String accNo) {
       BankAccount ba = accountMap.get(accNo);
       if(ba != null)
       {
         accountList.remove(ba);
         accountMap.remove(accNo);
         System.out.println("Account " + accNo + " closed.");
         return;
       }
       System.out.println("Account not found");
    }

    void searchAccount(String accNo) {
        BankAccount ba = accountMap.get(accNo);
        if(ba!= null)
        {
          System.out.println("Account found");
          return;
        }
          System.out.println("Account not found.");
    }

    void listAllAccounts() {
        for(BankAccount e : accountList)
        {
          e.printStatement();
        }
    }

    double totalDeposits() {
        double b=0;
        for(BankAccount e : accountList)
        {
          b += e.balance;
        }
        return b;
    }

    void findVIPCustomer() {
        BankAccount max = accountList.get(0);
        for(BankAccount e : accountList)
        {
          if(e.balance > max.balance)
            max = e;
        }
        System.out.println("VIP customer :");
        max.printStatement();
    }

    public static void main(String[] args) {
        BankBranch branch = new BankBranch();

        BankAccount z = new BankAccount("Zoya", "ZB001", 5000);
        BankAccount r = new BankAccount("Rashda", "RA800", 10000);
        BankAccount a = new BankAccount("Aman", "AM502", 3000);

        branch.openAccount(z);
        branch.openAccount(r);
        branch.openAccount(a);

        z.deposit(2000);
        z.withdraw(500);
        r.withdraw(3000);

        branch.listAllAccounts();
        branch.searchAccount("RA800");
        branch.searchAccount("XX999");

        System.out.println("Total deposits: ₹" + branch.totalDeposits());
        branch.findVIPCustomer();

        z.printHistory();   

        branch.closeAccount("AM502");
        branch.listAllAccounts();
    }
}