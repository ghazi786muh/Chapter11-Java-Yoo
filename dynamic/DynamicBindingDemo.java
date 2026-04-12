package dynamic;
// Main Classs
public class DynamicBindingDemo {
  public static void main(String[] args) {
    m(new GraduateStudent());
    m(new Student());
    m(new Person());
    m(new Object());
      }
    public static void m(Object x) {
          System.out.println(x.toString());
     }
}
// 2nd Class
    class GraduateStudent extends Student {
    }
    class Student extends Person {
    @Override // over ride Method
    public String toString() {
        return "Student" ;
   }
}
// Third Class
class Person extends Object {
@Override
 public String toString() {
 return "Person" ;
 }
}