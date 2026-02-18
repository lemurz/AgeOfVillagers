package aov.strategy;

import aov.village.Village;

public class CostCalculationStrategy implements VillageOperation {
    
    @Override
    public void execute(Village village) {
        System.out.println("========================================");
        System.out.println("       COST CALCULATION");
        System.out.println("========================================\n");
        
        double houseArea = village.getHouse().getArea();
        double houseCost = houseArea * village.getHouse().getCostMultiplier();
        
        double treeArea = village.getTree().getArea();
        double treeCost = treeArea * village.getTree().getCostMultiplier();
        
        double waterArea = village.getWaterSource().getArea();
        double waterCost = waterArea * village.getWaterSource().getCostMultiplier();
        
        double totalCost = houseCost + treeCost + waterCost;
        
        System.out.println("Component Cost Breakdown:");
        System.out.println("----------------------------------------");
        System.out.printf("%-20s: %.2f sq units × %.0f = $%.2f%n", 
            village.getHouse().getType(), 
            houseArea, 
            village.getHouse().getCostMultiplier(), 
            houseCost);
            
        System.out.printf("%-20s: %.2f sq units × %.0f = $%.2f%n", 
            village.getTree().getType(), 
            treeArea, 
            village.getTree().getCostMultiplier(), 
            treeCost);
            
        System.out.printf("%-20s: %.2f sq units × %.0f = $%.2f%n", 
            village.getWaterSource().getType(), 
            waterArea, 
            village.getWaterSource().getCostMultiplier(), 
            waterCost);
            
        System.out.println("----------------------------------------");
        System.out.printf("TOTAL COST: $%.2f%n", totalCost);
        System.out.println();
    }
}
