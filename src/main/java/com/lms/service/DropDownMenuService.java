package com.lms.service;

import java.util.ArrayList;
import java.util.List;
import com.lms.app.*;
import com.lms.dao.DropDownMenuDAO;

public class DropDownMenuService {
	public List<Publisher> readAllPublishers() {
		DropDownMenuDAO dropDownMenu=new DropDownMenuDAO();
		List<Publisher> publisherDetails=dropDownMenu.readAllPublishers();
		return publisherDetails;
	}
	public List<Department> readDeptDetaile(){
		DropDownMenuDAO dropDownMenu=new DropDownMenuDAO();
		List<Department> deptDetails=dropDownMenu.readDeptDetaile();
		return deptDetails;
	} 
	public List<BookInventory> readBookInventoryDetaile(){
		DropDownMenuDAO dropDownMenu=new DropDownMenuDAO();
		List<BookInventory> bookInventories= dropDownMenu.readBookInventoryDetaile();
		
		return bookInventories;
	}

}
