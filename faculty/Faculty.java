package faculty;
public class Faculty extends Employee {
  public static void main(String args[]) {
   new Faculty();
  }
  public Faculty() {
   super("WOw");
   System.out.println("Faculty");
  }
}
// Class 2
class Employee extends Person {
  public Employee() {
    super();
  // this("Employee Constructor");
   m(1, "From Employee");
   System.out.println("Now Employee FullFilled");
 }
  public Employee(String s) {
   super();
   System.out.println(s);
 }
}

class Person {
  public Person() {
  System.out.println("Persons");
 }
 public void m(int a, String b) {
  System.out.println(a + " " +b);
 }
}