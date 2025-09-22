package com.ots.service;

import java.util.ArrayList;
import java.util.List;

import com.ots.model.Drug;
import com.ots.model.DrugCategory;

public class DrugService {
    private List<Drug> drugs = new ArrayList<>();
    private CategoryService categoryService; 
    private int lastDrugId = 0;
    
    public DrugService(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
    
    public Drug createDrug (String code,String name, Double price, int categoryId) {
    	for(Drug drug:drugs) {
    		if(drug.getCode().equalsIgnoreCase(code)) {
    			System.out.println("Error : A drug with code "+code+ " already exists");
    			return null;
    		}
    	}
    	DrugCategory category = categoryService.findCategoryById(categoryId);
        if (category == null) {
            System.out.println("Error: Cannot find a category with ID: " + categoryId);
            return null;
        }
    	
    	lastDrugId++;
    	Drug newDrug = new Drug(lastDrugId,code,name,price,0,category);
    	drugs.add(newDrug);
    	System.out.println("Successfully created drug: " + newDrug.getName() + " (ID: " + newDrug.getId() + ")");
    	return newDrug;
    }
    
    public void displayAllDrugs(){
    	if (drugs.isEmpty()) {
            System.out.println("No drugs in the warehouse.");
            return;
        }

        System.out.println("\n--- List of All Drugs ---");
        System.out.printf("%-4s %-10s %-20s %-8s %-6s %-15s%n", 
                         "ID", "Code", "Name", "Price", "Stock", "Category");
        System.out.println("----------------------------------------------------------------");
        
        for (Drug drug : drugs) {
            System.out.printf("%-4d %-10s %-20s €%-7.2f %-6d %-15s%n",
                drug.getId(),
                drug.getCode(),
                drug.getName(),
                drug.getPrice(),
                drug.getStock(),
                drug.getCategory().getName()
            );
        }
    }
    
    public Drug findDrugById(int id) {
    	for(Drug drug:drugs) {
    		if(drug.getId()==id) {
    			return drug;
    		}
    	}
    	return null;
    }
    
    public void updateDrugStock (Drug drug,int quantityChange) {
    	drug.setStock(drug.getStock()+quantityChange);
    }
    
    public List<Drug> getAllDrugs(){
    	return new ArrayList<>(drugs);
    }
    
}
