

package account;

public class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount() {
        super();
        overdraftLimit = 0; 
    }
    public CheckingAccount(int userId, double initial_Balance, double overdraftLimit) {
        super(userId, initial_Balance);
        this.overdraftLimit = overdraftLimit; // getting That Overdraft Limit From the user Because 
        // It is Different For EveryOne and Also It IS a Test Programme
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }
    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    // Now Applying Condition
    @Override
    public void withdraw(double amount) {
        if (amount > getBalance() + overdraftLimit) {
            System.out.println("Withdrawal amount exceeds the overdraft limit!");
        }
        else {
            // If The Amount Is Less Than Or Equal To The Balance + Overdraft Limit, 
            // Then We Can Withdraw
            setBalance(getBalance() - amount);
        }
    }
    @Override
    public String toString() {
        return "------------" +
               "\nChecking Account Details:" +
               "\nID: " + getId() +
               "\nBalance: " + getBalance() +
               "\nOverdraft Limit: " + getOverdraftLimit() +
               "\nDate Created: " + getDateCreated() +
               "\n------------";
      }
    }  
