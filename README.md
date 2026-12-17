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
When ran the program attemps to load existing inventory from a file, and if nothing exists, it creates default spools.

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

### Input Rules
  1. Menu choices are numeric values 1-5
  2. Spool selection is also a numeric value input

### Default Data
  PLA, Bambulab, Black, 650g, $22.99
  PETG, Bambulab, White, 1000g, $34.99
  ABS, Bambulab, Green, 930g, $20.99

### Future Plans
  1. Print job and recipt history
  2. Console inventory commands (Add/Remove spools)

## Test Plan

  This test plan for this 3D printing application involves checking startup, menu actions, compatability checks, cost calculation, and file logic works as expected without crashing.
  First, the program will be ran without the inventory file to ensure the default filaments are loaded.
  Then, test again with the file to make sure the inventory loading works.
  Next, every navigation option will be tested one by one to ensure proper inplementation. 
  Also check if inventory file is still being updated properly after nav tests.
  Invalid inputs will be tested for all user input to ensure the program handles mistakes.
  Lastly, will check if the inventory txt file is saved between program runs.

## Debugging Summary

  During developement the issue that irised the most was errors involving invalid inputs.
  These were all foxed to keep the program easily accessible. I also encpuntered the issue of
  the scanner leaving extra \n so i needed to account for that too. I also realized that originally 
  my start job method didnt check for nozzle compatability or filament amount so i fixed that accordingly.

