package com.ots.main;

import com.ots.service.IWarehouseManager;
import com.ots.service.WarehouseFacade;
import com.ots.model.MovementType;
import java.time.LocalDate;

public class Main {

	public static void main(String[] args) {
		
System.out.println("=== OTS Hospital Warehouse Management System ===\n");
        
        // Initialize the system
        IWarehouseManager warehouseManager = new WarehouseFacade();

        // ----------------------------------------------------------------------
        // DEMO USE CASES
        // ----------------------------------------------------------------------
        
        System.out.println("1. Creating Drug Categories");
        // Create some categories 
        warehouseManager.createCategory("ANTIB", "Antibiotics", "Drugs that fight bacterial infections.");
        warehouseManager.createCategory("PAINK", "Painkillers", "Drugs for pain relief.");
        warehouseManager.createCategory("SUPP", "Supplements", "Vitamin and mineral supplements.");
        System.out.println();

        System.out.println("2. Creating New Drugs");
        // Create drugs 
        warehouseManager.createDrug("AMOX250", "Amoxicillin 250mg", 15.60, 1); // Category ID 1 (Antibiotics)
        warehouseManager.createDrug("IBU400", "Ibuprofen 400mg", 5.87, 2);     // Category ID 2 (Painkillers)
        warehouseManager.createDrug("VITC1K", "Vitamin C 1000mg", 8.32, 3);    // Category ID 3 (Supplements)
        System.out.println();

        System.out.println("3. Displaying All Drugs in the Warehouse");
        // Show all drugs (their initial stock should be 0)
        warehouseManager.displayAllDrugs();
        System.out.println();

        System.out.println("4. Creating Warehouse Movements (Import/Export)");
        // Let's import some stock for Amoxicillin and Ibuprofen
        System.out.println("- Importing stock for Amoxicillin...");
        warehouseManager.createMovement(MovementType.IMPORT, 1, 100, LocalDate.of(2023, 11, 20)); // Drug ID 1, 100 units
        
        System.out.println("- Importing stock for Ibuprofen...");
        warehouseManager.createMovement(MovementType.IMPORT, 2, 200, LocalDate.of(2023, 11, 21)); // Drug ID 2, 200 units
        
        // Export some Ibuprofen
        System.out.println("- Exporting stock for Ibuprofen...");
        warehouseManager.createMovement(MovementType.EXPORT, 2, 25, LocalDate.of(2023, 11, 25)); // Drug ID 2, 25 units
        
        // Export more than we have
        System.out.println("- Trying to export too much Ibuprofen...");
        warehouseManager.createMovement(MovementType.EXPORT, 2, 500, LocalDate.now()); // This should fail
        System.out.println();

        System.out.println("5. Displaying All Drugs Again (Stock should be updated)");
        // Show all drugs again to see the updated stock levels
        warehouseManager.displayAllDrugs();
        System.out.println();

        System.out.println("6. Displaying Export Movements for a Specific Drug and Date Range");
        // Show exports for Ibuprofen (ID: 2) between Nov 1 and Nov 30, 2023
        LocalDate startDate = LocalDate.of(2023, 11, 1);
        LocalDate endDate = LocalDate.of(2023, 11, 30);
        warehouseManager.displayExportsForDrugInDateRange(2, startDate, endDate); // Drug ID 2 (Ibuprofen)
        
        // show exports for a drug with no exports (Amoxicillin) to demonstrate the message
        System.out.println("\n- Checking exports for Amoxicillin (should be none)...");
        warehouseManager.displayExportsForDrugInDateRange(1, startDate, endDate); // Drug ID 1 (Amoxicillin)

        // ----------------------------------------------------------------------
        System.out.println("\n=== Demo Finished ===");
	}

}
