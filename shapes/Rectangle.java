package aov.shapes;

public class Rectangle implements Shape {
    private double width;
    private double height;
    private String name;
    
    public Rectangle(double width, double height, String name) {
        this.width = width;
        this.height = height;
        this.name = name;
    }
    
    @Override
    public double getArea() {
        return width * height;
    }
    
    @Override
    public void draw() {
        System.out.println("  Drawing Rectangle (" + name + ") " + width + "x" + height + " - Area: " + String.format("%.2f", getArea()));
    }
}
