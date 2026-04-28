package week8;
public class Account extends customer {
 private int accountNumber;
 private double balance;

 public Account(String firstName, String lastName, int accountNumber, double balance) {
     super(firstName, lastName);
     this.accountNumber = accountNumber;
     this.balance = balance;
 }

 public int getAccountNumber() {
     return accountNumber;
 }

 public double getBalance() {
     return balance;
 }

 public void deposit(double amount) {
     balance += amount;
     System.out.println("Deposited: " + amount);
 }

 public void withdraw(double amount) {
     if (amount <= balance) {
         balance -= amount;
         System.out.println("Withdrawn: " + amount);
     } else {
         System.out.println("Insufficient Balance");
     }
 }

 public void display() {
     System.out.println("Name: " + getFullName());
     System.out.println("Account Number: " + accountNumber);
     System.out.println("Balance: " + balance);
 }
}