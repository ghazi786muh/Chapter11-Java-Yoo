package shapes.test;

//import geometricshapes.Circle;
import shapes.geometricshapes.*;


public class Test {
 public static void main(String[] args) {
  // First Testing Circle
  Circle c = new Circle(4, "Purple", true);
  
  System.out.println(c.toString());
  System.out.println("=======================");
  // System.out.println("The color is " + c.getColor());
  // System.out.println("The radius is " + c.getRadius());
  // System.out.println("The area is " + c.getArea());
  // System.out.println("The diameter is " + c.getDiameter());
  // Second Rectangle
  Rectangle s = new Rectangle(2, 4, "Blue", true);
 //  s.Rectangle(2, 4, "Blue", true);
   System.out.println("\nA rectangle " + s.toString());
   System.out.println("The area is " + s.getArea());
   System.out.println("The perimeter is "+ s.getPerimeter());
  

 }
}