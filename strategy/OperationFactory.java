package aov.strategy;

public class OperationFactory {
    
    public static final String COST_CALCULATION = "COST";
    public static final String RESOURCE_ESTIMATION = "RESOURCE";
    public static final String REPORT_GENERATION = "REPORT";
    
    public static VillageOperation createOperation(String operationType) {
        if (operationType == null) {
            return null;
        }
        
        switch (operationType.toUpperCase()) {
            case COST_CALCULATION:
                return new CostCalculationStrategy();
            case RESOURCE_ESTIMATION:
                return new ResourceEstimationStrategy();
            case REPORT_GENERATION:
                return new ReportGenerationStrategy();
            default:
                return null;
        }
    }
}
