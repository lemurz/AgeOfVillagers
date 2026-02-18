package aov.factory;

import aov.components.*;

public class RuralVillageFactory implements VillageFactory {
    
    @Override
    public House createHouse() {
        return new MudHouse();
    }
    
    @Override
    public Tree createTree() {
        return new BananaTree();
    }
    
    @Override
    public WaterSource createWaterSource() {
        return new Pond();
    }
    
    @Override
    public String getVillageType() {
        return "Rural Village";
    }
}
