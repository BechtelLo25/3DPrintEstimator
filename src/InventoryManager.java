import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

// Manages inventory based on IO File
public class InventoryManager {
    private ArrayList<Filament> spools;

    public InventoryManager() {
        spools = new ArrayList<Filament>();
    }

    public void addSpool(Filament spool) {
        spools.add(spool);
    }

    public ArrayList<Filament> getSpools() {
        return spools;
    }

    // Load inventory complettely based on complete IO file
    public void loadInventory(String filename) {
        spools.clear();
        File file = new File(filename);

        try {
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                if (line.length() > 0) {
                    String[] parts = line.split(",");
                    String type = parts[0].trim();
                    String brand = parts[1].trim();
                    
                    String color = parts[2].trim();
                    double weight = Double.parseDouble(parts[3].trim());
                    double price = Double.parseDouble(parts[4].trim());

                    Filament spool = makeSpool(type, brand, color, weight, price);
                    spools.add(spool);
                }
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File wasnt found");
        }
    }

    // Create a spool
    private Filament makeSpool(String type, String brand, String color, double weight, double price) {
        if (type.equals("PLA")) {
            return new PLA(brand, color, weight, price);
        } else if (type.equals("PETG")) {
            return new PETG(brand, color, weight, price);
        } else if (type.equals("ABS")) {
            return new ABS(brand, color, weight, price);
        } else {
            return null;
        }
    }

    // 
    public void saveInventory(String filename) {
        try {
            PrintWriter writer = new PrintWriter(new File(filename));
            for (int i = 0; i < spools.size(); i++) {
                Filament spool = spools.get(i);
                writer.println(spool.toFileString());
            }
            writer.close();
        } catch (FileNotFoundException e) {
            System.out.println("File wasnt found");
        }
    }

    // Evaluate the print job based on temp, weight, and price
    public void evaluatePrintJob(Print job) {
        System.out.println("Evaluating: " + job.getJobName());
        boolean anyMatch = false;

        for (int i = 0; i < spools.size(); i++) {
            Filament spool = spools.get(i);
            boolean tempOk = spool.isTemperatureCompatible(job.getPrinterMaxTemp());
            boolean enoughWeight = spool.getWeightRemainingGrams() >= job.getRequiredGrams();

            if (tempOk == false) {
                System.out.println(" Too Hot " + spool.getMaterial() + " needs to be b/w "
                        + spool.getMinNozzleTemp() + " and " + job.getPrinterMaxTemp());
            } else if (enoughWeight == false) {
                System.out.println(" Low Weight " + spool.getMaterial() + " (" + spool.getColor()
                        + ") has " + spool.getWeightRemainingGrams() + "g, needs " + job.getRequiredGrams() + "g");
            } else {
                anyMatch = true;
                double cost = job.calculateTotalJobCost(spool);
                System.out.println(" Ready " + spool.getMaterial() + " - " + spool.getBrand()
                        + " (" + spool.getColor() + ") = $" + String.format("%.2f", cost));
            }
        }

        if (anyMatch == false) {
            System.out.println("No spool can run this right now.");
        }
    }

    // Recursive method for getting all spool values
    private double sumSpoolValues(int index) {
        if (index >= spools.size()) {
            return 0.0;
        }
        Filament spool = spools.get(index);
        double valueHere = spool.calculateMaterialCost(spool.getWeightRemainingGrams());
        return valueHere + sumSpoolValues(index + 1);
    }

    public void displayInventory() {
        System.out.println("Spool Inventory:");
        for (int i = 0; i < spools.size(); i++) {
            System.out.println((i + 1) + ". " + spools.get(i).toString());
        }
    }
}