package aov.components;

import aov.shapes.Shape;

public interface Tree extends Shape {
    String getType();
    double getCostMultiplier();
}
