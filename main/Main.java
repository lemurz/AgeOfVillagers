package aov.main;

import aov.factory.VillageFactory;
import aov.factory.TropicalVillageFactory;
import aov.factory.RuralVillageFactory;
import aov.village.Village;
import aov.strategy.VillageOperation;
import aov.strategy.CostCalculationStrategy;
import aov.strategy.ResourceEstimationStrategy;
import aov.strategy.ReportGenerationStrategy;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        displayWelcome();
        
        int choice = getVillageChoice(scanner);
        
        VillageFactory factory = createFactory(choice);
        
        if (factory == null) {
            System.out.println("Invalid choice. Exiting...");
            scanner.close();
            return;
        }
        
        System.out.println("\n🏗️  Creating " + factory.getVillageType() + "...\n");
        Village village = new Village(factory);
        
        village.displayVillage();
        
        System.out.println("\n🔧 Executing Village Operations...\n");
        
        VillageOperation reportStrategy = new ReportGenerationStrategy();
        reportStrategy.execute(village);
        
        VillageOperation costStrategy = new CostCalculationStrategy();
        costStrategy.execute(village);
        
        VillageOperation resourceStrategy = new ResourceEstimationStrategy();
        resourceStrategy.execute(village);
        
        displayClosing();
        
        scanner.close();
    }
    
    private static void displayWelcome() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║                                        ║");
        System.out.println("║      AGE OF VILLAGERS (AoV)           ║");
        System.out.println("║   Village Creation Module v1.0         ║");
        System.out.println("║                                        ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println();
    }
    
    private static int getVillageChoice(Scanner scanner) {
        System.out.println("Select Village Type:");
        System.out.println("----------------------------------------");
        System.out.println("1. Tropical Village");
        System.out.println("   → Brick House");
        System.out.println("   → Mango Tree");
        System.out.println("   → Swimming Pool");
        System.out.println();
        System.out.println("2. Rural Village");
        System.out.println("   → Mud House");
        System.out.println("   → Banana Tree");
        System.out.println("   → Pond");
        System.out.println("----------------------------------------");
        System.out.print("Enter your choice (1 or 2): ");
        
        int choice = 0;
        try {
            choice = scanner.nextInt();
        } catch (Exception e) {
            choice = 0;
        }
        
        return choice;
    }
    
    private static VillageFactory createFactory(int choice) {
        switch (choice) {
            case 1:
                return new TropicalVillageFactory();
            case 2:
                return new RuralVillageFactory();
            default:
                return null;
        }
    }
    
    private static void displayClosing() {
        System.out.println("========================================");
        System.out.println("    Village Creation Complete! ✓");
        System.out.println("========================================");
        System.out.println();
        System.out.println("Design Patterns Demonstrated:");
        System.out.println("  ✓ Abstract Factory Pattern");
        System.out.println("  ✓ Composite Pattern");
        System.out.println("  ✓ Strategy Pattern");
        System.out.println();
        System.out.println("Thank you for using Age of Villagers!");
        System.out.println();
    }
}
