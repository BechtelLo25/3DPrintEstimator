public class Filament implements CostCalculator {
    private String material;
    private String brand;
    private String color;
    private double weightRemainingGrams;
    private double pricePerKg;
    private int minNozzleTemp;
    private int maxNozzleTemp;

    // Constructs a filament object based on parameters
    public Filament(String material, String brand, String color,
                    double weightRemainingGrams, double pricePerKg,
                    int minNozzleTemp, int maxNozzleTemp) {
        this.material = material;
        this.brand = brand;
        this.color = color;
        this.weightRemainingGrams = weightRemainingGrams;
        this.pricePerKg = pricePerKg;
        this.minNozzleTemp = minNozzleTemp;
        this.maxNozzleTemp = maxNozzleTemp;
    }

    // Get filament material
    public String getMaterial() {
        return material;
    }

    // Get filament brand
    public String getBrand() {
        return brand;
    }

    // Get filament color
    public String getColor() {
        return color;
    }

    // Get filament weight left
    public double getWeightRemainingGrams() {
        return weightRemainingGrams;
    }

    // Get filament price per Kg
    public double getPricePerKg() {
        return pricePerKg;
    }

    // Get filament min nozzle temp
    public int getMinNozzleTemp() {
        return minNozzleTemp;
    }

    // Get filament max nozzle temp
    public int getMaxNozzleTemp() {
        return maxNozzleTemp;
    }

    // Calculates material cost based on grams used
    public double calculateMaterialCost(double gramsUsed) {
        double pricePerGram = pricePerKg / 1000.0;
        return gramsUsed * pricePerGram;
    }

    // Recursive method that makes ant spool after the first one is 5% of
    public double calculateBulkSpoolCost(int spoolCount) {
        if (spoolCount <= 0) {
            return 0.0;
        } else if (spoolCount == 1) {
            return pricePerKg;
        } else {
            double discountedSpool = pricePerKg * 0.95;
            return discountedSpool + calculateBulkSpoolCost(spoolCount - 1);
        }
    }

    public boolean isTemperatureCompatible(int maxPrinterTemp) {
        if (maxPrinterTemp >= minNozzleTemp) {
            return true;
        } else {
            return false;
        }
    }


    public boolean deductFilament(double gramsUsed) {
        if (gramsUsed <= weightRemainingGrams) {
            weightRemainingGrams = weightRemainingGrams - gramsUsed;
            return true;
        } else {
            return false;
        }
    }

    // A toString formatted for the IO file
    public String toFileString() {
        return material + "," + brand + "," + color + "," + weightRemainingGrams + "," + pricePerKg;
    }

    @Override
    public String toString() {
        return "[" + material + "] " + brand + " - " + color + " | Remaining: " + weightRemainingGrams + "g" + " | $" + pricePerKg + "/kg" + " | Temp: " + minNozzleTemp + "-" + maxNozzleTemp + "C";
    }
}