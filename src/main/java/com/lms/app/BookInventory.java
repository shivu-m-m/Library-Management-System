package com.lms.app;

public class BookInventory {
	private int inventoryId;
	private String inventoryTitle;
	private int totaleCount;
	private int availableCount;
	private int volume;
	
	public BookInventory() {}

	public BookInventory(int inventoryId, String inventoryTitle, int totleCount, int availableCount, int volume) {
		super();
		this.inventoryId = inventoryId;
		this.inventoryTitle = inventoryTitle;
		this.totaleCount = totleCount;
		this.availableCount = availableCount;
		this.volume = volume;
	}

	public int getInventoryId() {
		return inventoryId;
	}

	public void setInventoryId(int inventoryId) {
		this.inventoryId = inventoryId;
	}

	public String getInventoryTitle() {
		return inventoryTitle;
	}

	public void setInventoryTitle(String inventoryTitle) {
		this.inventoryTitle = inventoryTitle;
	}

	public int getTotaleCount() {
		return totaleCount;
	}

	public void setTotaleCount(int totleCount) {
		this.totaleCount = totleCount;
	}

	public int getAvailableCount() {
		return availableCount;
	}

	public void setAvailableCount(int availableCount) {
		this.availableCount = availableCount;
	}

	public int getVolume() {
		return volume;
	}

	public void setVolume(int volume) {
		this.volume = volume;
	}
	@Override
	public String toString() {
		return ("Inventory ID : "+this.inventoryId+" Inventory Title : "+this.inventoryTitle+" Total Count : "+this.totaleCount+" Available Count : "+this.availableCount+" Volume : "+this.volume);
	}

}
