package aov.shapes;

public class Circle implements Shape {
    private double radius;
    private String name;
    
    public Circle(double radius, String name) {
        this.radius = radius;
        this.name = name;
    }
    
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
    
    @Override
    public void draw() {
        System.out.println("  Drawing Circle (" + name + ") with radius " + radius + " - Area: " + String.format("%.2f", getArea()));
    }
}
