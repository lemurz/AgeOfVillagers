package aov.factory;

import aov.components.*;

public class TropicalVillageFactory implements VillageFactory {
    
    @Override
    public House createHouse() {
        return new BrickHouse();
    }
    
    @Override
    public Tree createTree() {
        return new MangoTree();
    }
    
    @Override
    public WaterSource createWaterSource() {
        return new SwimmingPool();
    }
    
    @Override
    public String getVillageType() {
        return "Tropical Village";
    }
}
