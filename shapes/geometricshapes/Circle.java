package shapes.geometricshapes;


public class Circle extends GeometricObject {
 private double radius;
 public Circle() {
 }
 public Circle(double radius) {
   super();
  this.radius = radius;
 }
 public Circle(double radius, String color, boolean filled) {
  super(color, filled);
  this.radius = radius;
 }
 public double getRadius() {
  return this.radius;
 }
 public void setRadius(double userRadius) {
  this.radius = userRadius;
 }
 public double getArea() {
  return radius * radius * Math.PI;
 }
 public double getPerimeter() {
  //2pir
  return 2 * Math.PI * radius;
 }
 public double getDiameter() {
  return 2 * radius;
 }
 @Override
 public String toString() {
  return "This Circle Created On: "+super.toString()+"\nRadius Is: "+getRadius();
     
  
 }
}