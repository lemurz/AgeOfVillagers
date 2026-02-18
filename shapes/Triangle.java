package aov.shapes;

public class Triangle implements Shape {
    private double base;
    private double height;
    private String name;
    
    public Triangle(double base, double height, String name) {
        this.base = base;
        this.height = height;
        this.name = name;
    }
    
    @Override
    public double getArea() {
        return 0.5 * base * height;
    }
    
    @Override
    public void draw() {
        System.out.println("  Drawing Triangle (" + name + ") base=" + base + ", height=" + height + " - Area: " + String.format("%.2f", getArea()));
    }
}
