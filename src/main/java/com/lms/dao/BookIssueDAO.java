package com.lms.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.lms.app.BookIssue;
import com.lms.app.User;

public class BookIssueDAO {
	public int issueBook(BookIssue bookIssue) {
		DBConnection dbconnection=new DBConnection();
		int isBookIssued=0;
		try {
			Connection connection=dbconnection.getConnection();
			PreparedStatement preparedstatement=connection.prepareStatement("insert into BookIssue(bookId,bookInventoryId,userId,issueDate,dueDate) values (?,?,?,?,?)");
			preparedstatement.setInt(1, bookIssue.getBookId());
			preparedstatement.setInt(2, bookIssue.getBookInventoryId());
			preparedstatement.setString(3, bookIssue.getUserId());
			preparedstatement.setDate(4, bookIssue.getIssueDate());
			preparedstatement.setDate(5, bookIssue.getDueDate());
			isBookIssued=preparedstatement.executeUpdate();
			AdditionalFeaturesDAO additionalFeaturesDAO=new AdditionalFeaturesDAO();
			additionalFeaturesDAO.updateBookStatus(bookIssue.getBookId(),false);
			additionalFeaturesDAO.updateBookCount(bookIssue.getBookInventoryId(),-1);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return isBookIssued;
		
	}
	public List<BookIssue> listAllIssuedBooks() throws ClassNotFoundException {
		DBConnection dbconnection=new DBConnection();
		List<BookIssue> bookissues=new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=dbconnection.getConnection();
			PreparedStatement preparedstatement=connection.prepareStatement("select * from BookIssue");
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
	public List<BookIssue> listOfLastOneMonthIssuedBooks(LocalDate today, LocalDate oneWeekBack) throws ClassNotFoundException {
		Date todayDate=Date.valueOf(today);
		Date oneWeekBackDate=Date.valueOf(oneWeekBack);
		DBConnection dbconnection=new DBConnection();
		List<BookIssue> bookissues=new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=dbconnection.getConnection();
			PreparedStatement preparedstatement=connection.prepareStatement("select * from BookIssue where issueDate between ? and ?");
			preparedstatement.setDate(1, oneWeekBackDate);
			preparedstatement.setDate(2, todayDate);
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
	public List<BookIssue> listLastWeekIssuedBooks(LocalDate today, LocalDate oneWeekBack) throws ClassNotFoundException {
		Date todayDate=Date.valueOf(today);
		Date oneWeekBackDate=Date.valueOf(oneWeekBack);
		DBConnection dbconnection=new DBConnection();
		List<BookIssue> bookissues=new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=dbconnection.getConnection();
			PreparedStatement preparedstatement=connection.prepareStatement("select * from BookIssue where issueDate between ? and ?");
			preparedstatement.setDate(1, oneWeekBackDate);
			preparedstatement.setDate(2, todayDate);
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
	public int isBookAvailable(int bookInventoryId) {
		DBConnection dbconnection=new DBConnection();
		int bookId=0;
		Connection connection;
		try {
			connection = dbconnection.getConnection();
			PreparedStatement preparedstatement=connection.prepareStatement("select * from Book where bookInventoryId=?;");
			preparedstatement.setInt(1, bookInventoryId);
			ResultSet available=preparedstatement.executeQuery();
			System.out.println(bookInventoryId);
			while(available.next()) {
				boolean bookStatus=available.getBoolean("bookStatus");
				if(bookStatus) {
					bookId = available.getInt("bookID");
				}
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return bookId;
	}
	

}
