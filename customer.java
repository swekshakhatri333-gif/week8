package week8;
public class customer {
 protected String firstName;
 protected String lastName;

 public customer(String firstName, String lastName) {
     this.firstName = firstName;
     this.lastName = lastName;
 }

 public String getFullName() {
     return firstName + " " + lastName;
 }
}