package aov.main;

import aov.factory.VillageFactory;
import aov.factory.VillageFactoryProducer;
import aov.village.Village;
import aov.village.VillageBuilder;
import aov.strategy.VillageOperation;
import aov.strategy.OperationFactory;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        displayWelcome();
        
        int choice = getVillageChoice(scanner);
        
        VillageFactory factory = VillageFactoryProducer.getFactory(choice);
        
        if (factory == null) {
            System.out.println("Invalid choice. Exiting...");
            scanner.close();
            return;
        }
        
        System.out.println("\n🏗️  Creating " + factory.getVillageType() + "...\n");
        Village village = VillageBuilder.createVillage(factory);
        
        village.displayVillage();
        
        System.out.println("\n🔧 Executing Village Operations...\n");
        
        VillageOperation reportStrategy = OperationFactory.createOperation(OperationFactory.REPORT_GENERATION);
        reportStrategy.execute(village);
        
        VillageOperation costStrategy = OperationFactory.createOperation(OperationFactory.COST_CALCULATION);
        costStrategy.execute(village);
        
        VillageOperation resourceStrategy = OperationFactory.createOperation(OperationFactory.RESOURCE_ESTIMATION);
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
    
    private static void displayClosing() {
        System.out.println("========================================");
        System.out.println("    Village Creation Complete! ✓");
        System.out.println("========================================");
        System.out.println();
        System.out.println("Design Patterns Demonstrated:");
        System.out.println("  ✓ Abstract Factory Pattern");
        System.out.println("  ✓ Factory Pattern (OperationFactory)");
        System.out.println("  ✓ Factory Pattern (VillageFactoryProducer)");
        System.out.println("  ✓ Factory Pattern (VillageBuilder)");
        System.out.println("  ✓ Composite Pattern");
        System.out.println("  ✓ Strategy Pattern");
        System.out.println();
        System.out.println("Thank you for using Age of Villagers!");
        System.out.println();
    }
}
