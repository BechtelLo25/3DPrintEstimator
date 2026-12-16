public class PETG extends Filament {
    public PETG(String brand, String color, double weightRemainingGrams, double pricePerKg) {
        // Actual PLA print temperatures
        super("PETG", brand, color, weightRemainingGrams, pricePerKg, 230, 250);
    }
}