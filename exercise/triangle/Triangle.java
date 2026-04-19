package exercise.triangle;

import shapes.geometricshapes.*;

public class Triangle extends GeometricObject {
    private double side1;
    private double side2;
    private double side3;

    public Triangle() {
        super();
        this.side1 = 1.0;
        this.side2 = 1.0;
        this.side3 = 1.0;
    }

    public Triangle(double side1, double side2, double side3) {
        super();
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    public Triangle(double side1, double side2, double side3, String color, boolean filled) {
        super(color, filled);
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }
    
    public void setSides(double side1, double side2, double side3) {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    public double getSide1() {
        return this.side1;
    }


    public double getSide2() {
        return this.side2;
    }


    public double getSide3() {
        return this.side3;
    }

    public double getArea() {
       return ((1.0 / 2.0) * (this.side1) * (this.side2));
    }

    public double getPerimeter() {
           return (this.side1 + this.side2 + this.side3);
    }
    @Override
    public String toString() {
       return super.toString() + "\n" + "Triangle Side1: " + this.side1 + "\n Side2: " + this.side2 + " \n Side3: " + this.side3;
    }

}