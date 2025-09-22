package com.ots.model;

import java.time.LocalDate;

public class WarehouseMovement {
	private Integer id;
    private MovementType type; 
    private Drug drug;         
    private Integer quantity;
    private LocalDate movementDate;
    
	public WarehouseMovement(Integer id, MovementType type, Drug drug, Integer quantity, LocalDate movementDate) {
		this.id = id;
		this.type = type;
		this.drug = drug;
		this.quantity = quantity;
		this.movementDate = movementDate;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public MovementType getType() {
		return type;
	}

	public void setType(MovementType type) {
		this.type = type;
	}

	public Drug getDrug() {
		return drug;
	}

	public void setDrug(Drug drug) {
		this.drug = drug;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public LocalDate getMovementDate() {
		return movementDate;
	}

	public void setMovementDate(LocalDate movementDate) {
		this.movementDate = movementDate;
	}
    
    
}
