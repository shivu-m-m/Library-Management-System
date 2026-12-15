package com.lms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.lms.app.Book;

public class BookDAO {
	public int addBook(Book book) {
		int isBookAdded=0;
		DBConnection dbConnection=new DBConnection();
		try {
			Connection connection=dbConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement("insert into Book(bookInventoryId,deptId,title,publisherId,authorName,volume,price) values (?,?,?,?,?,?,?)");
			preparedStatement.setInt(1, book.getBookInventoryId());
			preparedStatement.setInt(2, book.getDeptId());
			preparedStatement.setString(3, book.getTitle());
			preparedStatement.setInt(4, book.getPublisherId());
			preparedStatement.setString(5, book.getAuthorName());
			preparedStatement.setInt(6, book.getVolume());
			preparedStatement.setDouble(7, book.getPrice());
			isBookAdded=preparedStatement.executeUpdate();
			} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return isBookAdded;
		
	}
	public int removeBook(int bookId) {
		int isBookremoved=0;
		DBConnection dbConnection=new DBConnection();
		try {
			Connection connection=dbConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement("update book set bookStatus=false where bookId=?");
			preparedStatement.setInt(1, bookId);
			isBookremoved=preparedStatement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return isBookremoved;
		
	}
	public List<Book> listAllBooks(){
		DBConnection dbConnection=new DBConnection();
		List<Book> bookDetails=new ArrayList<>();
		try {
			Connection connection=dbConnection.getConnection();
			PreparedStatement preparedstatement=connection.prepareStatement("select * from Book");
			ResultSet resultSet=preparedstatement.executeQuery();
			while(resultSet.next()) {
				int bookId=resultSet.getInt("bookId");
				int bookTypeId=resultSet.getInt("bookInventoryId");
				int deptId=resultSet.getInt("deptId");
				String title=resultSet.getString("title");
				int publisherId=resultSet.getInt("publisherId");
				String authorName=resultSet.getString("authorName");
				int volume=resultSet.getInt("volume");
				double price=resultSet.getDouble("price");
				boolean bookStatus=resultSet.getBoolean("bookStatus");
				bookDetails.add(new Book(bookId,bookTypeId,deptId,title,publisherId,authorName,volume,price,bookStatus));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return bookDetails;
	}
	

}
