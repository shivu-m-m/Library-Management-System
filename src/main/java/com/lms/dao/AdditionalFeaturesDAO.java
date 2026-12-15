package com.lms.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.lms.app.Book;
import com.lms.app.BookIssue;
import com.lms.app.User;

public class AdditionalFeaturesDAO {
	public List<Book> searchBookByTitle(String bookTitle) {
		DBConnection dbconnection=new DBConnection();
		List<Book> bookDetails=new ArrayList<>();

		try {
			Connection  connection=dbconnection.getConnection();
			String sql="%"+bookTitle+"%";
			PreparedStatement preparedStatement=connection.prepareStatement("SELECT * FROM Book WHERE title LIKE ?;");
			preparedStatement.setString(1, sql);
			ResultSet resultSet=preparedStatement.executeQuery();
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
	public List<String> listMostBorrowedBooks(){
		DBConnection dbconnection=new DBConnection();
		List<String> borrowDetails=new ArrayList<>();
		try {
			Connection  connection=dbconnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement("SELECT bookId, COUNT(*) AS borrowCount FROM BookIssue GROUP BY bookId ORDER BY borrowCount DESC LIMIT 2;");
					
			ResultSet resultSet=preparedStatement.executeQuery();
			while(resultSet.next()) {
				int book_id=resultSet.getInt("bookId");
				preparedStatement=connection.prepareStatement("SELECT * FROM Book WHERE bookId=?;");
				preparedStatement.setInt(1, book_id);
				ResultSet resultS=preparedStatement.executeQuery();
				while(resultS.next()) {
					int bookId=resultS.getInt("bookId");
					String title=resultS.getString("title");
					int borrowCount=resultSet.getInt("borrowCount");
					String borrowedBook="Book ID : "+bookId+" Title : "+title+" Borrow Count : "+borrowCount;
					borrowDetails.add(borrowedBook);
				}
				
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return borrowDetails;
	}
	public List<BookIssue> listRangIssuedBooks(LocalDate fromDate,LocalDate toDate) throws ClassNotFoundException{
		Date from=Date.valueOf(fromDate);
		Date to=Date.valueOf(toDate);
		DBConnection dbconnection=new DBConnection();
		List<BookIssue> bookissues=new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=dbconnection.getConnection();
			PreparedStatement preparedstatement=connection.prepareStatement("select * from BookIssue where issueDate between ? and ?");
			preparedstatement.setDate(1, from);
			preparedstatement.setDate(2, to);
			ResultSet resultset=preparedstatement.executeQuery();
			while(resultset.next()) {
				int issueId=resultset.getInt("issueId");
				int bookId=resultset.getInt("bookid");
				int bookInventoryId=resultset.getInt("bookInventoryId");
				String userId=resultset.getString("userId");
				Date issueDate=resultset.getDate("issueDate");
				Date duedate=resultset.getDate("dueDate");
				boolean issueStatus=resultset.getBoolean("issueStatus");
				bookissues.add(new BookIssue(issueId,bookId,bookInventoryId,userId,issueDate,duedate,issueStatus));
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return bookissues;
	}
	
	public void updateBookStatus(int bookId,boolean status) throws SQLException {
		DBConnection dbconnection=new DBConnection();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=dbconnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement("update Book set bookStatus=? where bookId=?");
			preparedStatement.setBoolean(1, status);
			preparedStatement.setInt(2, bookId);
			preparedStatement.executeUpdate();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public void updateBookCount(int bookId,int count) throws SQLException {
	DBConnection dbconnection=new DBConnection();
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=dbconnection.getConnection();
		PreparedStatement preparedStatement=connection.prepareStatement("update BookInventory set availableCount=availableCount+ ? where bookInventoryId=?");
		preparedStatement.setInt(1, count);
		preparedStatement.setInt(2, bookId);
		preparedStatement.executeUpdate();
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		}
	}
	public void updateIssueStatus(int issueId,boolean status) throws SQLException {
	DBConnection dbconnection=new DBConnection();
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=dbconnection.getConnection();
		PreparedStatement preparedStatement=connection.prepareStatement("update BookIssue set issueStatus=? where issueId=?;");
		preparedStatement.setBoolean(1, status);
		preparedStatement.setInt(2, issueId);
		preparedStatement.executeUpdate();
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		}
	
	}
	public int getInventoryId(int issueId) throws SQLException {
		DBConnection dbconnection=new DBConnection();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=dbconnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement("select bookInventoryId from BookIssue where issueId=?");
			preparedStatement.setInt(1, issueId);
			ResultSet resultset=preparedStatement.executeQuery();
			while(resultset.next()) {
				int bookInventoryId=resultset.getInt("bookInventoryId");
				return bookInventoryId;
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0;
	}
	public int getBookId(int issueId) throws SQLException {
		DBConnection dbconnection=new DBConnection();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=dbconnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement("select bookId from BookIssue where issueId=?");
			preparedStatement.setInt(1, issueId);
			ResultSet resultset=preparedStatement.executeQuery();
			while(resultset.next()) {
				int bookId=resultset.getInt("bookId");
				return bookId;
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0;
		
	}
	public int addUsers(List<User> userDetails) throws ClassNotFoundException {
		DBConnection dbconnection=new DBConnection();
		int result=0;
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=dbconnection.getConnection();
			for(User user: userDetails) {
				System.out.println(user.getUserId()+user.getDeptId());
				PreparedStatement preparedstatement=connection.prepareStatement("insert into User(userId,name,deptId,phoneNumber,type) values (?,?,?,?,?)");
				preparedstatement.setString(1, user.getUserId());
				preparedstatement.setString(2, user.getName());
				preparedstatement.setInt(3, user.getDeptId());
				preparedstatement.setLong(4, user.getPhoneNumber());
				preparedstatement.setString(5, String.valueOf(user.getType()));
				result=preparedstatement.executeUpdate();
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;
	}
		
	

}


