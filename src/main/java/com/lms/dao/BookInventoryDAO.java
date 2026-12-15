package com.lms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import java.sql.ResultSet;

import com.lms.app.BookInventory;

public class BookInventoryDAO {
	public int addNewInventory(BookInventory bookInventoryDetails) {
		int isBookAdded=0;
		DBConnection dbConnection=new DBConnection();
		try {
			Connection connection=dbConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement("insert into BookInventory (inventoryTitle,totalCount,availableCount,volume) values (?,?,?,?)");
			preparedStatement.setString(1, bookInventoryDetails.getInventoryTitle());
			preparedStatement.setInt(2, bookInventoryDetails.getTotaleCount());
			preparedStatement.setInt(3, bookInventoryDetails.getAvailableCount());
			preparedStatement.setInt(4, bookInventoryDetails.getVolume());
			isBookAdded=preparedStatement.executeUpdate();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return isBookAdded;
		
	}
	public List<BookInventory> listAllInventory() {
		DBConnection dbConnection=new DBConnection();
		List<BookInventory> bookInventoryDetails=new ArrayList<>();
		try {
			Connection connection=dbConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement("select * from BookInventory");
			ResultSet resultSet=preparedStatement.executeQuery();
			while(resultSet.next()) {
				int inventoryId=resultSet.getInt("bookInventoryId");
				String inventoryTitle=resultSet.getString("inventoryTitle");
				int totleCount=resultSet.getInt("totalCount");
				int availableCount=resultSet.getInt("availableCount");
				int volume=resultSet.getInt("volume");
				bookInventoryDetails.add(new BookInventory(inventoryId, inventoryTitle, totleCount, availableCount, volume));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return bookInventoryDetails;
		
	}
	public List<BookInventory> searchByTitle(String title) {
		DBConnection dbConnection=new DBConnection();
		List<BookInventory> searchTitleDetails=new ArrayList<>();
		try {
			Connection connection=dbConnection.getConnection();
			String sql="%"+title+"%";
			PreparedStatement preparedStatement=connection.prepareStatement("select * from BookInventory where inventoryTitle like ?");
			preparedStatement.setString(1, sql);
			ResultSet resultSet=preparedStatement.executeQuery();
			while(resultSet.next()) {
				int inventoryId=resultSet.getInt("bookInventoryId");
				String inventoryTitle=resultSet.getString("inventoryTitle");
				int totleCount=resultSet.getInt("totalCount");
				int availableCount=resultSet.getInt("availableCount");
				int volume=resultSet.getInt("volume");
				searchTitleDetails.add(new BookInventory(inventoryId, inventoryTitle, totleCount, availableCount, volume));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return searchTitleDetails;
	}

}
