package exercise.test;

import java.util.Scanner;

import exercise.triangle.Triangle;
import shapes.geometricshapes.GeometricObject;

public class TestTriangle {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      GeometricObject tr1 = new Triangle();
      System.out.println("Enter Three Sides Of Triangle");
      ((Triangle) tr1).setSides(input.nextDouble(), input.nextDouble(), input.nextDouble());

      System.out.print("Enter Background: ");
      tr1.setFilled(input.nextBoolean());
      input.nextLine(); // Consume the leftover newline
      System.out.print("Enter Color: ");
      tr1.setColor(input.nextLine());

      
      System.out.println(tr1.toString() + "\nArea: " + ((Triangle) tr1).getArea() + "\nPerimeter: " + ((Triangle) tr1).getPerimeter());
      input.close();
   }
}