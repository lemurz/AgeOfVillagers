package aov.strategy;

import aov.village.Village;

public class ResourceEstimationStrategy implements VillageOperation {
    
    @Override
    public void execute(Village village) {
        System.out.println("========================================");
        System.out.println("     RESOURCE ESTIMATION");
        System.out.println("========================================\n");
        
        double houseArea = village.getHouse().getArea();
        double treeArea = village.getTree().getArea();
        double waterArea = village.getWaterSource().getArea();
        
        String houseType = village.getHouse().getType();
        String treeType = village.getTree().getType();
        String waterType = village.getWaterSource().getType();
        
        System.out.println("Estimated Resources Required:");
        System.out.println("----------------------------------------");
        
        if (houseType.equals("Brick House")) {
            int bricks = (int)(houseArea * 100);
            int cement = (int)(houseArea * 5);
            System.out.println("For " + houseType + ":");
            System.out.println("  - Bricks: " + bricks + " units");
            System.out.println("  - Cement Bags: " + cement + " bags");
            System.out.println("  - Steel Bars: " + (int)(houseArea * 2) + " units");
        } else if (houseType.equals("Mud House")) {
            int mudUnits = (int)(houseArea * 80);
            int thatch = (int)(houseArea * 3);
            System.out.println("For " + houseType + ":");
            System.out.println("  - Mud Units: " + mudUnits + " units");
            System.out.println("  - Thatch Bundles: " + thatch + " bundles");
            System.out.println("  - Wooden Poles: " + (int)(houseArea * 1.5) + " units");
        }
        
        System.out.println("\nFor " + treeType + ":");
        System.out.println("  - Wood Units: " + (int)(treeArea * 10) + " units");
        System.out.println("  - Fertilizer: " + (int)(treeArea * 2) + " kg");
        System.out.println("  - Saplings: 1 unit");
        
        System.out.println("\nFor " + waterType + ":");
        if (waterType.equals("Swimming Pool")) {
            System.out.println("  - Concrete: " + (int)(waterArea * 50) + " cubic units");
            System.out.println("  - Tiles: " + (int)(waterArea * 20) + " sq units");
            System.out.println("  - Filtration System: 1 unit");
        } else if (waterType.equals("Pond")) {
            System.out.println("  - Excavation: " + (int)(waterArea * 30) + " cubic units");
            System.out.println("  - Clay Lining: " + (int)(waterArea * 10) + " units");
            System.out.println("  - Aquatic Plants: " + (int)(waterArea * 5) + " units");
        }
        
        double totalWater = (houseArea * 50) + (treeArea * 20) + (waterArea * 100);
        System.out.println("\nTotal Water Required: " + (int)totalWater + " liters");
        System.out.println();
    }
}
