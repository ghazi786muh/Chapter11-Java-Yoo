package account;

import java.util.Date;
// Making it Abstract Because We Don't Need To Create An Object Of Account Class, 
// We Just Need To Create 
// An Object Of Checking Account And Saving Account Class
public abstract class Account {
  private int id;
  private double balance;
// Interest Rate Same For EveryOne
  private static double annualInterestRate;
// Date
  private Date dateCreated = new Date();
// Constructors
  public Account() {
  }
  public Account(int userId, double initial_Balance) {
   this.id = userId;
   this.balance = initial_Balance;
  }
// Id Setter/Mutator
  public void setId(int newId) {
   this.id = newId;
  }
// Id Getter/Accessor
  public int getId() {
   return this.id;
  }
// Balance Setter/Mutator & Getter/Accessor
  public void setBalance(double newBalance) {
   this.balance = newBalance;
  }
  public double getBalance() {
   return this.balance;
  }
// Interest Rate Setter/Mutator & Accessor/Getter
  public void setInterestRate(double rate) {
// In Percentage Form
   this.annualInterestRate = rate;
  }
  public double getInterestRate() {
   return this.annualInterestRate;
  }
// Accessor Only For Date
  public Date getDateCreated() {
   return this.dateCreated;
  }
// Getting Monthly Interest Rate
  public double getMonthlyInterestRate() {
   return (annualInterestRate / 100) / 12;
  } 
// Getting Monthly Interest
  public double getMonthlyInterest() {
   return this.balance * getMonthlyInterestRate();
  }
// Abstract, have to implement in child classes Withdraw Method
  public abstract void withdraw(double amount); 
  //  if (amount > this.balance) {
  //    System.out.println("In-Sufficient Balance!");
  //     }
  //  else {
  //    this.balance -= amount;
  //     }
  // }
// Deposit Method
  public void deposit(double amount) {
   this.balance += amount;
  }

  public abstract String toString(); // Abstract Method To Print The Details Of The Account, 
  // We Will Implement It In The Child Classes Because The Details Are Different For Both Accounts
}