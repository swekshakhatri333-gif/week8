package week8;
public class Transaction {

 public void transfer(Account sender, Account receiver, double amount) {
     if (sender.getBalance() >= amount) {
         sender.withdraw(amount);
         receiver.deposit(amount);
         System.out.println("Transferred " + amount + " successfully.");
     } else {
         System.out.println("Transfer Failed: Insufficient Balance");
     }
 }
}