package com.ots.model;

public class Drug {
	private Integer id;
    private String code;
    private String name;
    private Double price;
    private Integer stock;
    private DrugCategory category;
    
	public Drug(Integer id, String code, String name, Double price, Integer stock, DrugCategory category) {
		this.id = id;
		this.code = code;
		this.name = name;
		this.price = price;
		this.stock = stock;
		this.category = category;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

	public DrugCategory getCategory() {
		return category;
	}

	public void setCategory(DrugCategory category) {
		this.category = category;
	}
    
    
}
