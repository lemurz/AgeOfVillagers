package aov.components;

import aov.shapes.Circle;
import aov.shapes.CompositeShape;
import aov.shapes.Rectangle;

public class MangoTree extends CompositeShape implements Tree {
    private static final double COST_MULTIPLIER = 10.0;
    
    public MangoTree() {
        super("Mango Tree");
        buildTree();
    }
    
    private void buildTree() {
        addShape(new Rectangle(2, 10, "Trunk"));
        
        addShape(new Circle(5, "Crown"));
        addShape(new Circle(3, "Upper Leaves"));
    }
    
    @Override
    public String getType() {
        return "Mango Tree";
    }
    
    @Override
    public double getCostMultiplier() {
        return COST_MULTIPLIER;
    }
}
