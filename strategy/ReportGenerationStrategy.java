package aov.strategy;

import aov.village.Village;

public class ReportGenerationStrategy implements VillageOperation {
    
    @Override
    public void execute(Village village) {
        System.out.println("========================================");
        System.out.println("      VILLAGE SUMMARY REPORT");
        System.out.println("========================================\n");
        
        System.out.println("Village Type: " + village.getVillageType());
        System.out.println();
        
        System.out.println("Components:");
        System.out.println("----------------------------------------");
        System.out.printf("%-20s: %s (Area: %.2f sq units)%n", 
            "House", 
            village.getHouse().getType(), 
            village.getHouse().getArea());
            
        System.out.printf("%-20s: %s (Area: %.2f sq units)%n", 
            "Tree", 
            village.getTree().getType(), 
            village.getTree().getArea());
            
        System.out.printf("%-20s: %s (Area: %.2f sq units)%n", 
            "Water Source", 
            village.getWaterSource().getType(), 
            village.getWaterSource().getArea());
        
        System.out.println("----------------------------------------");
        System.out.printf("Total Village Area: %.2f sq units%n", village.getTotalArea());
        System.out.println();
        
        System.out.println("Cost Multipliers:");
        System.out.println("----------------------------------------");
        System.out.printf("%-20s: %.0f per sq unit%n", 
            village.getHouse().getType(), 
            village.getHouse().getCostMultiplier());
            
        System.out.printf("%-20s: %.0f per sq unit%n", 
            village.getTree().getType(), 
            village.getTree().getCostMultiplier());
            
        System.out.printf("%-20s: %.0f per sq unit%n", 
            village.getWaterSource().getType(), 
            village.getWaterSource().getCostMultiplier());
        
        System.out.println();
        
        double totalCost = (village.getHouse().getArea() * village.getHouse().getCostMultiplier()) +
                          (village.getTree().getArea() * village.getTree().getCostMultiplier()) +
                          (village.getWaterSource().getArea() * village.getWaterSource().getCostMultiplier());
        
        System.out.println("Financial Summary:");
        System.out.println("----------------------------------------");
        System.out.printf("Estimated Total Cost: $%.2f%n", totalCost);
        System.out.println();
        
        System.out.println("Status: Ready for Construction");
        System.out.println();
    }
}
