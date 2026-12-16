public class Print {
    private String jobName;
    private double requiredGrams;
    private double requiredHours;
    private int printerMaxTemp;

    // Helps account for electricity
    private static final double HOURLY_MACHINE_RATE = 0.50;

    public Print(String jobName, double requiredGrams, double requiredHours, int printerMaxTemp) {
        this.jobName = jobName;
        this.requiredGrams = requiredGrams;
        this.requiredHours = requiredHours;
        this.printerMaxTemp = printerMaxTemp;
    }

    public String getJobName() {
        return jobName;
    }

    public double getRequiredGrams() {
        return requiredGrams;
    }

    public double getRequiredHours() {
        return requiredHours;
    }

    public int getPrinterMaxTemp() {
        return printerMaxTemp;
    }

    public double calculateTotalJobCost(Filament filament) {
        double materialCost = filament.calculateMaterialCost(requiredGrams);

        // Accounts for Electricity Cost

        double machineCost = requiredHours * HOURLY_MACHINE_RATE;
        return materialCost + machineCost;
    }
}