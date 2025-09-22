package com.ots.service;

import com.ots.model.DrugCategory;
import com.ots.model.MovementType;
import com.ots.model.Drug;
import java.time.LocalDate;

public interface IWarehouseManager {
	DrugCategory createCategory(String code, String name, String description);
    Drug createDrug(String code, String name, Double price, int categoryId);
    void displayAllDrugs();
    boolean createMovement(MovementType type, int drugId, int quantity, LocalDate date);
    void displayExportsForDrugInDateRange(int drugId, LocalDate startDate, LocalDate endDate);
    
    //getters just in case
    CategoryService getCategoryService();
    DrugService getDrugService();
    MovementService getMovementService();
}
