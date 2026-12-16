// Interface for calculating material cost and printer compatibility
public interface CostCalculator {
    double calculateMaterialCost(double gramsUsed);
    
    boolean isTemperatureCompatible(int maxPrinterTemp);
}