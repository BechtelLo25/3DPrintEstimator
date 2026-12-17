# 3DPrintEstimator
## Proposal

This project will be a 3D printing job cost estimator designed to help track spools, nozzle
temperature compatibility, and material costs. The design will include a Filament superclass with
Standard PLA and other filament subclasses. There will be a CostCalculator interface
implemented. It will also have a PrintJob and InventoryManager class to evaluate filament
availability and filament cost. The program will read and write to text files, use loops,
conditionals, and recursive methods to handle filament cost logic, and will be on Github

## ReadMe

This 3D printing Job Cost Estimator tracks filament spool inventory, evaluates print jobs, ealuates print compatability, updates filaments, and others.

### Features
  1. View Inventory  | Displays available filament spools and their information.
  2. Evaluate Print  | Asks for job name, needed filament, print time, and max temp, and then evaluates the job.
  3. Run Print Job   | Lists spools, lets user select one, and begins a print job if it has compatable filament amount and temp.
  4. Calculate Cost  | Calculates the total cost of purchasing an amount of spools.
  5. Save and Exit   | Allows you to save and exit for future use.

### Project Structure
  Main.java: Creates a sample 3D printing interface.
  Inventory Manager: Handles storing and writing data to the IO file.
  Filament: Represents a spool of filament and it's subclasses (PLA, ABS, PETG) are all specific filaments.
  Print: Houses print job details and computes total job cost.

### IO File
  inventory.txt is loaded upon running main, but when any job is completed the inventory.txt file is overwritten to reflect the new and accurate information

## Test Plan

  This program will be sufficiently tested if all classes handle startup, menu navigation, compatability checls, and error cases are caught.

## Debugging Summary

  Issues I encountered:
    

