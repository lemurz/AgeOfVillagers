package aov.factory;

import aov.components.House;
import aov.components.Tree;
import aov.components.WaterSource;

public interface VillageFactory {
    House createHouse();
    Tree createTree();
    WaterSource createWaterSource();
    String getVillageType();
}
