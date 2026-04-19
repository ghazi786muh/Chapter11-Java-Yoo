package account;

public class TestAccount {
    public static void main(String[] args) {
        // cannot do this anymore — Account is abstract
        // Account a = new Account(1001, 500.0); 
        // must create savings or checking
        SavingAccount saving   = new SavingAccount(1001, 1000.0);
        CheckingAccount checking = new CheckingAccount(1002, 500.0, 200.0);
        // set interest rate — static so applies to ALL accounts
        saving.setInterestRate(3.5);
        // print details
        System.out.println(saving.toString());
        System.out.println(checking.toString());
        // test saving account
        System.out.println("=== Saving Account Tests ===");
        saving.deposit(500.0);
        System.out.println("After deposit $500 → balance: " + saving.getBalance());
        saving.withdraw(300.0);     
        System.out.println("After withdraw $300 → balance: " + saving.getBalance());
        saving.withdraw(5000.0);    
        System.out.println("After failed withdraw → balance: " + saving.getBalance());
        System.out.println("Monthly Interest: " + saving.getMonthlyInterest());
        // test checking account
        System.out.println("\n=== Checking Account Tests ===");
        checking.deposit(200.0);
        System.out.println("After deposit $200 → balance: " + checking.getBalance());
        checking.withdraw(600.0);  
        System.out.println("After withdraw $600 → balance: " + checking.getBalance());
        checking.withdraw(500.0);   
        System.out.println("After failed withdraw → balance: " + checking.getBalance());
        // print updated details
        System.out.println("\n=== Updated Details ===");
        System.out.println(saving.toString());
        System.out.println(checking.toString());
    }
}