package com.lms.app;

public class Book {
	private int bookId;
	private int bookInventoryId;
	private int deptId;
	private String title;
	private int publisherId;
	private String authorName;
	private int volume;
	private double price;
	private boolean bookStatus;
	public Book() {}
	
	public Book(int bookId, int bookInventoryId, int deptId, String title, int publisherId, String authorName, int volume, double price,boolean bookStatus) {
		super();
		this.bookId = bookId;
		this.bookInventoryId=bookInventoryId;
		this.deptId = deptId;
		this.title = title;
		this.publisherId = publisherId;
		this.authorName = authorName;
		this.volume = volume;
		this.price = price;
		this.bookStatus=bookStatus;
	}
	
	public int getBookId() {
		return bookId;
	}
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}
	
	
	public int getBookInventoryId() {
		return bookInventoryId;
	}

	public void setBookInventoryId(int bookInventoryId) {
		this.bookInventoryId = bookInventoryId;
	}

	public int getDeptId() {
		return deptId;
	}
	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public int getPublisherId() {
		return publisherId;
	}
	public void setPublisherId(int publisherId) {
		this.publisherId = publisherId;
	}
	public String getAuthorName() {
		return authorName;
	}
	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}
	public int getVolume() {
		return volume;
	}
	public void setVolume(int volume) {
		this.volume = volume;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public boolean getBookStatus() {
		return bookStatus;
	}

	public void setBookStatus(boolean bookStatus) {
		this.bookStatus = bookStatus;
	}

	@Override
	public String toString() {
		return "Book ID :"+this.bookId+" Book Inventory Id : "+this.bookInventoryId +" Department ID : "+this.deptId+" Title : "+this.title+" Publisher Id : "+this.publisherId+" Auther Name : "+this.authorName+" volume : "+this.volume+" Price : "+this.price+" Book Statue : "+this.bookStatus;
	}
	
	

}
