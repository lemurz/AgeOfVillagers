package aov.village;

import aov.factory.VillageFactory;

public class VillageBuilder {
    
    public static Village createVillage(VillageFactory factory) {
        if (factory == null) {
            return null;
        }
        return new Village(factory);
    }
}
