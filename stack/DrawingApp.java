package stack;

import shapes.geometricshapes.*;
import java.util.ArrayList;

public class DrawingApp {
    private ArrayList<GeometricObject> canvas = new ArrayList<>();
    private StackArrayList undoStack = new StackArrayList();

    public void addShape(GeometricObject shape) {
            canvas.add(shape);
            undoStack.push(shape);
    }

    public void undo() {
        if (!undoStack.isEmpty()) {

            canvas.remove((GeometricObject) undoStack.peek());
            undoStack.pop();
        } else {
            System.out.println("No actions to undo.");
        }
    }

    public void canvasStatus() {
        System.out.println("Current Canvas:");
        for (GeometricObject shape : canvas) {
            System.out.println("Color: "+ shape.getColor());
        }
    }
}