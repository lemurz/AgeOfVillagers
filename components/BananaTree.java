package aov.components;

import aov.shapes.Circle;
import aov.shapes.CompositeShape;
import aov.shapes.Rectangle;

public class BananaTree extends CompositeShape implements Tree {
    private static final double COST_MULTIPLIER = 8.0;
    
    public BananaTree() {
        super("Banana Tree");
        buildTree();
    }
    
    private void buildTree() {
        addShape(new Rectangle(1.5, 8, "Trunk"));
        
        addShape(new Circle(4, "Leaves"));
    }
    
    @Override
    public String getType() {
        return "Banana Tree";
    }
    
    @Override
    public double getCostMultiplier() {
        return COST_MULTIPLIER;
    }
}
