package account;

public class SavingAccount extends Account {
    public SavingAccount(int id, double balance) {
        super(id, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > super.getBalance()) {
            System.out.println("In-Sufficient Balance!");
        } else {
            super.setBalance(super.getBalance() - amount);  
        }
    }
    @Override
    public String toString() {
        return "------------" +
               "\nSaving Account Details:" +
               "\nID: " + getId() +
               "\nBalance: " + getBalance() +
               "\nDate Created: " + getDateCreated() +
               "\n------------";
    }
}