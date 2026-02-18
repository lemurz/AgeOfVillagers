package aov.factory;

public class VillageFactoryProducer {
    
    public static final int TROPICAL_VILLAGE = 1;
    public static final int RURAL_VILLAGE = 2;
    
    public static VillageFactory getFactory(int villageType) {
        switch (villageType) {
            case TROPICAL_VILLAGE:
                return new TropicalVillageFactory();
            case RURAL_VILLAGE:
                return new RuralVillageFactory();
            default:
                return null;
        }
    }
}
