package aov.components;

import aov.shapes.Circle;
import aov.shapes.CompositeShape;

public class Pond extends CompositeShape implements WaterSource {
    private static final double COST_MULTIPLIER = 20.0;
    
    public Pond() {
        super("Pond");
        buildPond();
    }
    
    private void buildPond() {
        addShape(new Circle(6, "Pond Water"));
        addShape(new Circle(2, "Center Deep Area"));
    }
    
    @Override
    public String getType() {
        return "Pond";
    }
    
    @Override
    public double getCostMultiplier() {
        return COST_MULTIPLIER;
    }
}
