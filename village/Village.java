package aov.village;

import aov.components.House;
import aov.components.Tree;
import aov.components.WaterSource;
import aov.factory.VillageFactory;

public class Village {
    private House house;
    private Tree tree;
    private WaterSource waterSource;
    private String villageType;
    
    public Village(VillageFactory factory) {
        this.villageType = factory.getVillageType();
        this.house = factory.createHouse();
        this.tree = factory.createTree();
        this.waterSource = factory.createWaterSource();
    }
    
    public void displayVillage() {
        System.out.println("\n========================================");
        System.out.println("       " + villageType.toUpperCase());
        System.out.println("========================================\n");
        
        house.draw();
        System.out.println();
        
        tree.draw();
        System.out.println();
        
        waterSource.draw();
        System.out.println();
    }
    
    public House getHouse() {
        return house;
    }
    
    public Tree getTree() {
        return tree;
    }
    
    public WaterSource getWaterSource() {
        return waterSource;
    }
    
    public String getVillageType() {
        return villageType;
    }
    
    public double getTotalArea() {
        return house.getArea() + tree.getArea() + waterSource.getArea();
    }
}
