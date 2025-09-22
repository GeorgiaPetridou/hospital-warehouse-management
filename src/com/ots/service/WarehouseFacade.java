package com.ots.service;

import java.time.LocalDate;

import com.ots.model.Drug;
import com.ots.model.DrugCategory;
import com.ots.model.MovementType;

public class WarehouseFacade implements IWarehouseManager{
	private CategoryService categoryService;
    private DrugService drugService;
    private MovementService movementService;
    
    public WarehouseFacade() {
    	this.categoryService = new CategoryService();
        this.drugService = new DrugService(this.categoryService);
        this.movementService = new MovementService(this.drugService);
    }

	@Override
	public DrugCategory createCategory(String code, String name, String description) {
		return categoryService.createCategory(code, name, description);
	}

	@Override
	public Drug createDrug(String code, String name, Double price, int categoryId) {
		return drugService.createDrug(code, name, price, categoryId);
	}

	@Override
	public void displayAllDrugs() {
		drugService.displayAllDrugs();
		
	}

	@Override
	public boolean createMovement(MovementType type, int drugId, int quantity, LocalDate date) {
		return movementService.createMovement(type, drugId, quantity, date);
	}

	@Override
	public void displayExportsForDrugInDateRange(int drugId, LocalDate startDate, LocalDate endDate) {
		movementService.displayExportsForDrugInDateRange(drugId, startDate, endDate);
		
	}

	@Override
	public CategoryService getCategoryService() {
		return categoryService;
	}

	@Override
	public DrugService getDrugService() {
		return drugService;
	}

	@Override
	public MovementService getMovementService() {
		return movementService;
	}
    
    
}
