package aov.components;

import aov.shapes.Shape;

public interface House extends Shape {
    String getType();
    double getCostMultiplier();
}
