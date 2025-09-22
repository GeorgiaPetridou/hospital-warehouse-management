package com.ots.service;
import com.ots.model.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MovementService {
	
    private List<WarehouseMovement> movements = new ArrayList<>();
    
    private int lastMovementId = 0;
    
    private DrugService drugService;
    
	public MovementService(DrugService drugService) {
		this.drugService = drugService;
		System.out.println("Warehouse Service initialized...");
	}
    
	public boolean createMovement(MovementType type, int drugId, int quantity, LocalDate date) {
		Drug drug = drugService.findDrugById(drugId);
		//does the drug exist?
		if (drug == null) {
			System.out.println("Error: Cannot find drug with id: "+drugId);
			return false;
		}
		//is there enough stock in case of export?
		if(type == MovementType.EXPORT && quantity>drug.getStock()) {
			System.out.println("Error: Cannot export "+quantity+" units of "+drug.getName()+"...");
			System.out.println("Only "+drug.getStock()+" units remaining");
			return false;
		}
		//now create movement
		lastMovementId++;
		WarehouseMovement movement = new WarehouseMovement(lastMovementId,type,drug,quantity,date);
		movements.add(movement);
		
		//update the stock
		int quantityChange = (type==MovementType.IMPORT)? quantity : -quantity;
		drugService.updateDrugStock(drug,quantityChange);
		
		System.out.println(type + " recorded: " + quantity + " units of " + drug.getName() + ". New stock: " + drug.getStock());
		return true;
	}
	
	public void displayExportsForDrugInDateRange (int drugId,LocalDate startDate,LocalDate endDate) {
		Drug drug = drugService.findDrugById(drugId);
		if (drug == null) {
            System.out.println("Error: Cannot find a drug with ID: " + drugId);
            return;
        }
		System.out.println("\n--- Export movements for " + drug.getName() + " between " + startDate + " and " + endDate + " ---");
        boolean found = false;
        for(WarehouseMovement mov:movements) {
        	if(mov.getType()== MovementType.EXPORT && mov.getDrug().getId()==drugId && 
        			!mov.getMovementDate().isBefore(startDate) && !mov.getMovementDate().isAfter(endDate)) {
        		System.out.println("Date: "+mov.getMovementDate()+" \nQuantity: "+ mov.getQuantity());
        		found = true;
        	}
        }
        if(!found) {
        	System.out.println("No export movements found for the specified criteria");
        }
	}
	
	public List<WarehouseMovement> getAllMovements(){
		return new ArrayList<>(movements);
	}
}

