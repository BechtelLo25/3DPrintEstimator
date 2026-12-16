public class StandardPLA extends Filament {
    public StandardPLA(String brand, String color, double weightRemainingGrams, double pricePerKg) {
        // Actual PLA print temperatures
        super("StandardPLA", brand, color, weightRemainingGrams, pricePerKg, 190, 220);
    }
}