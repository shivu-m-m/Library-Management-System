package com.lms.service;

import java.util.List;

import com.lms.app.BookInventory;
import com.lms.dao.BookInventoryDAO;

public class BookInventoryService {
	public int addNewInventory(BookInventory bookInventoryDetails) {
		BookInventoryDAO bookInventoryDAO=new BookInventoryDAO();
		int isBookInventoryAdded=bookInventoryDAO.addNewInventory(bookInventoryDetails);
		return isBookInventoryAdded;
	}
	public List<BookInventory> listAllInventory(){
		BookInventoryDAO bookInventoryDAO=new BookInventoryDAO();
		List<BookInventory> bookInventoryDetails=bookInventoryDAO.listAllInventory();
		return bookInventoryDetails;
	}
	public List<BookInventory> searchByTitle(String title) {
		BookInventoryDAO bookInventoryDAO=new BookInventoryDAO();
		List<BookInventory> searchTitleDetails=bookInventoryDAO.searchByTitle(title);
		return searchTitleDetails;
	}
}
