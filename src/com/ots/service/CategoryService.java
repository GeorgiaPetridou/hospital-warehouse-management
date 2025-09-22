package com.ots.service;

import java.util.ArrayList;
import java.util.List;

import com.ots.model.DrugCategory;

public class CategoryService {
	private List<DrugCategory> categories = new ArrayList<>();
	
	private int lastCategoryId = 0;
	
	public DrugCategory createCategory (String code,String name, String description) {
    	for(DrugCategory category:categories) {
    		if(category.getCode().equalsIgnoreCase(code)) {
    			System.out.println("Error : A drug category with code "+code+ " already exists");
    			return null;
    		}
    	}
    	lastCategoryId++;
    	DrugCategory newCategory = new DrugCategory(lastCategoryId,code,name,description);
    	categories.add(newCategory);
    	System.out.println("Successfully created drug category: " + newCategory.getName() + " (ID: " + newCategory.getId() + ")");
    	return newCategory;
    }
	
	public DrugCategory findCategoryById(int id) {
        for (DrugCategory category : categories) {
            if (category.getId() == id) {
                return category;
            }
        }
        return null;
    }
	
	public List<DrugCategory> getAllCategories() {
        return new ArrayList<>(categories); 
    }
}
