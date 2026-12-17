public class PLA extends Filament {
    public PLA(String brand, String color, double weightRemainingGrams, double pricePerKg) {
        // Actual PLA print temperatures
        super("PLA", brand, color, weightRemainingGrams, pricePerKg, 190, 220);
    }
}