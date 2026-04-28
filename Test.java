package week8;
public class Test {
 public static void main(String[] args) {

     Account acc1 = new Account("Denni", "Basnet", 1001, 5000);
     Account acc2 = new Account("Sweksha", "Khatri", 1002, 3000);

     System.out.println("Before Transaction:");
     acc1.display();
     acc2.display();

     acc1.deposit(1000);
     acc2.withdraw(500);

     Transaction t = new Transaction();
     t.transfer(acc1, acc2, 2000);

     System.out.println("\nAfter Transaction:");
     acc1.display();
     acc2.display();
 }
}