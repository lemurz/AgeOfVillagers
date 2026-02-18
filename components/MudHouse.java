package aov.components;

import aov.shapes.CompositeShape;
import aov.shapes.Rectangle;
import aov.shapes.Triangle;

public class MudHouse extends CompositeShape implements House {
    private static final double COST_MULTIPLIER = 30.0;
    
    public MudHouse() {
        super("Mud House");
        buildHouse();
    }
    
    private void buildHouse() {
        addShape(new Rectangle(8, 6, "Front Wall"));
        addShape(new Rectangle(8, 6, "Back Wall"));
        addShape(new Rectangle(6, 6, "Left Wall"));
        addShape(new Rectangle(6, 6, "Right Wall"));
        
        addShape(new Triangle(8, 4, "Front Roof"));
        addShape(new Triangle(8, 4, "Back Roof"));
    }
    
    @Override
    public String getType() {
        return "Mud House";
    }
    
    @Override
    public double getCostMultiplier() {
        return COST_MULTIPLIER;
    }
}
