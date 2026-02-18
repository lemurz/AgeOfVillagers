package aov.shapes;

import java.util.ArrayList;
import java.util.List;

public class CompositeShape implements Shape {
    private List<Shape> shapes;
    private String name;
    
    public CompositeShape(String name) {
        this.shapes = new ArrayList<>();
        this.name = name;
    }
    
    public void addShape(Shape shape) {
        shapes.add(shape);
    }
    
    public void removeShape(Shape shape) {
        shapes.remove(shape);
    }
    
    @Override
    public double getArea() {
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.getArea();
        }
        return totalArea;
    }
    
    @Override
    public void draw() {
        System.out.println(name + " (Total Area: " + String.format("%.2f", getArea()) + "):");
        for (Shape shape : shapes) {
            shape.draw();
        }
    }
}
