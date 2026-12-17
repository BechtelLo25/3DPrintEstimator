import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();
        String inventoryFile = "inventory.txt";

        // Loads current inventory to begin the program.
        manager.loadInventory(inventoryFile);

        if (manager.getSpools().size() == 0) {
            manager.addSpool(new PLA("Bambulab", "Black", 650.0, 22.99));
            manager.addSpool(new PETG("Bambulab", "White", 1000.0, 34.99));
            manager.addSpool(new ABS("Bambulab", "Green", 930.0, 20.99));
            manager.saveInventory(inventoryFile);
        }

        Scanner input = new Scanner(System.in);
        boolean running = true;

        // User Nav
        while (running) {
            System.out.println();
            System.out.println("3D Printing Job Cost Estimator:");
            System.out.println("1. View Inventory");
            System.out.println("2. Evaluate Print Job");
            System.out.println("3. Run Print Job & Save Receipt");
            System.out.println("4. Calculate Bulk Spool Cost");
            System.out.println("5. Save & Exit");
            System.out.print("Enter choice: ");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                manager.displayInventory();
            } else if (choice == 2) {
                Print job = readPrintJob(input);

                manager.evaluatePrintJob(job);
            } else if (choice == 3) {
                manager.displayInventory();
                ArrayList<Filament> spools = manager.getSpools();

                System.out.print("Choose spool number: ");
                int index = input.nextInt() - 1;
                input.nextLine();

                if (index >= 0 && index < spools.size()) {
                    Print job = readPrintJob(input);
                    Filament spool = spools.get(index);

                    // Check compatability and filament amount before Starting Job
                    if (spool.isTemperatureCompatible(job.getPrinterMaxTemp()) == false) {
                        System.out.println("Printer max temp is too low.");
                    } else if (spool.deductFilament(job.getRequiredGrams()) == false) {
                        System.out.println("Not enough filament left.");
                    } else {
                        double cost = job.calculateTotalJobCost(spool);
                        System.out.println("Print complete. Estimated cost: $"
                                + String.format("%.2f", cost));
                        saveReceipt("report.txt", job, spool, cost);
                        manager.saveInventory(inventoryFile);
                    }
                } else {
                    System.out.println("Invalid");
                }
            } else if (choice == 4) {
                manager.displayInventory();
                ArrayList<Filament> spools = manager.getSpools();

                System.out.print("Choose spool number: ");
                int index = input.nextInt() - 1;
                System.out.print("How many spools: ");
                int count = input.nextInt();
                input.nextLine();

                if (index >= 0 && index < spools.size()) {
                    Filament spool = spools.get(index);
                    double bulkCost = spool.calculateBulkSpoolCost(count);
                    System.out.println("Total cost for " + count + " spool(s): $" + String.format("%.2f", bulkCost));
                } else {
                    System.out.println("Invalid");
                }
            } else if (choice == 5) {
                manager.saveInventory(inventoryFile);
                System.out.println("Exited.");
                running = false;
            } else {
                System.out.println("Invalid");
            }
        }

        input.close();
    }

    private static Print readPrintJob(Scanner input) {
        System.out.print("Job: ");
        String name = input.nextLine();
        System.out.print("Filament needed: ");
        double grams = input.nextDouble();
        System.out.print("Print time: ");
        double hours = input.nextDouble();
        System.out.print("Printer max nozzle temp: ");
        int maxTemp = input.nextInt();
        input.nextLine();
        return new Print(name, grams, hours, maxTemp);
    }

    private static void saveReceipt(String filename, Print job, Filament spool, double cost) {
        try {
            PrintWriter writer = new PrintWriter(new File(filename));
            writer.println("3D Print Job Receipt");
            writer.println("Job: " + job.getJobName());
            writer.println("Filament: " + spool.getMaterial() + " (" + spool.getBrand() + " " + spool.getColor() + ")");
            writer.println("Grams Used: " + job.getRequiredGrams());
            writer.println("Hours: " + job.getRequiredHours());
            writer.println("Total Cost: $" + String.format("%.2f", cost));
            writer.close();
            System.out.println("Receipt saved to " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("Error");
        }
    }
}