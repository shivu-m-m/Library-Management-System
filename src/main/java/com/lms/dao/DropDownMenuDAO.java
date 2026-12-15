package com.lms.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.lms.app.Publisher;
import com.lms.app.BookInventory;
import com.lms.app.Department;


public class DropDownMenuDAO {
	public List<Publisher> readAllPublishers() {
		List<Publisher> publisherDetails= new ArrayList<Publisher>();
		DBConnection dbConnection = new DBConnection();
		try {
			Connection connection=dbConnection.getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement("select * from Publisher");
			ResultSet resultSet = preparedStatement.executeQuery();
			while(resultSet.next()) {
				int publisherId=resultSet.getInt("publisherId");
				String publisherName=resultSet.getString("publisherName");
				String address=resultSet.getString("address");
				publisherDetails.add(new Publisher(publisherId, publisherName, address));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return publisherDetails;
	}
	
	public List<Department> readDeptDetaile(){
		List<Department> deptDetails= new ArrayList<Department>();
		DBConnection dbConnection = new DBConnection();
		try {
			Connection connection=dbConnection.getConnection();
			PreparedStatement preparedStatement= connection.prepareStatement("select * from Department");
			ResultSet resultSet = preparedStatement.executeQuery();
			while(resultSet.next()) {
				int deptId=resultSet.getInt("deptID");
				String deptName=resultSet.getString("deptName");
				deptDetails.add(new Department(deptId, deptName));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return deptDetails;
	}
	public List<BookInventory> readBookInventoryDetaile(){
		List<BookInventory> bookInventories= new ArrayList<BookInventory>();
		DBConnection dbConnection = new DBConnection();
		try {
			Connection connection=dbConnection.getConnection();
			PreparedStatement preparedStatement= connection.prepareStatement("select * from BookInventory");
			ResultSet resultSet = preparedStatement.executeQuery();
			while(resultSet.next()) {
				int bookInventoryId=resultSet.getInt("bookInventoryId");
				String inventoryTitle=resultSet.getString("inventoryTitle");
				int totalCount=resultSet.getInt("totalCount");
				int availableCount=resultSet.getInt("availableCount");
				int volume=resultSet.getInt("volume");
				bookInventories.add(new BookInventory(bookInventoryId, inventoryTitle, availableCount, availableCount, volume));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return bookInventories;
	}

}
