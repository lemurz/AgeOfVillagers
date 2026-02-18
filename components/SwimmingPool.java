package aov.components;

import aov.shapes.CompositeShape;
import aov.shapes.Rectangle;

public class SwimmingPool extends CompositeShape implements WaterSource {
    private static final double COST_MULTIPLIER = 40.0;
    
    public SwimmingPool() {
        super("Swimming Pool");
        buildPool();
    }
    
    private void buildPool() {
        addShape(new Rectangle(15, 8, "Pool Base"));
        addShape(new Rectangle(15, 2, "Pool Deck"));
    }
    
    @Override
    public String getType() {
        return "Swimming Pool";
    }
    
    @Override
    public double getCostMultiplier() {
        return COST_MULTIPLIER;
    }
}
