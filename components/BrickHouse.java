package aov.components;

import aov.shapes.CompositeShape;
import aov.shapes.Rectangle;
import aov.shapes.Triangle;

public class BrickHouse extends CompositeShape implements House {
    private static final double COST_MULTIPLIER = 50.0;
    
    public BrickHouse() {
        super("Brick House");
        buildHouse();
    }
    
    private void buildHouse() {
        addShape(new Rectangle(10, 8, "Front Wall"));
        addShape(new Rectangle(10, 8, "Back Wall"));
        addShape(new Rectangle(8, 8, "Left Wall"));
        addShape(new Rectangle(8, 8, "Right Wall"));
        
        addShape(new Triangle(10, 5, "Front Roof"));
        addShape(new Triangle(10, 5, "Back Roof"));
    }
    
    @Override
    public String getType() {
        return "Brick House";
    }
    
    @Override
    public double getCostMultiplier() {
        return COST_MULTIPLIER;
    }
}
