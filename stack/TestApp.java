package stack;

import shapes.geometricshapes.*;
public class TestApp {
    public static void main(String[] args) {
        DrawingApp app = new DrawingApp();
        app.addShape(new Circle(5, "Red", true));
        app.addShape(new Rectangle(4, 6, "Blue", false));
        app.addShape(new Circle(3, "Green", true));

        app.canvasStatus();
        System.out.println("--------------------------------");
        app.undo();
        app.canvasStatus();
        System.out.println("--------------------------------");
        app.undo();
        app.canvasStatus();
    }
}