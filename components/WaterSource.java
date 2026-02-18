package aov.components;

import aov.shapes.Shape;

public interface WaterSource extends Shape {
    String getType();
    double getCostMultiplier();
}
