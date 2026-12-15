package com.lms.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.lms.app.ReturnBook;

public class ReturnBookDAO {
	public int returnBook(int issueId,Date returnDate,double fineAmount) {
		int isBookReturned=0;
		DBConnection dbConnection=new DBConnection();
		try {
			Connection connection=dbConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement("insert into BookReturn (issueId,returnDate,fineAmount)  values (?,?,?);");
			preparedStatement.setInt(1, issueId);
			preparedStatement.setDate(2, returnDate);
			preparedStatement.setDouble(3, fineAmount);
			isBookReturned= preparedStatement.executeUpdate();
			AdditionalFeaturesDAO additionalFeaturesDAO=new AdditionalFeaturesDAO();
			additionalFeaturesDAO.updateBookStatus(additionalFeaturesDAO.getBookId(issueId),true);
			additionalFeaturesDAO.updateBookCount(additionalFeaturesDAO.getInventoryId(issueId),+1);
			additionalFeaturesDAO.updateIssueStatus(issueId,true);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return isBookReturned;
		
	}
	public List<ReturnBook> listReturnedBooksNoFine() {
		DBConnection dbConnection=new DBConnection();
		List<ReturnBook> returnBook=new ArrayList<ReturnBook>();
		try {
			Connection connection=dbConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement("select * from BookReturn;");
			ResultSet resultSet=preparedStatement.executeQuery();
			while(resultSet.next()) {
				if(resultSet.getDouble("fineAmount")==0.0) {
					int returnId= resultSet.getInt("returnId");
					int issueId=resultSet.getInt("issueId");
					Date returnDate=resultSet.getDate("returnDate");
					double fineAmount=resultSet.getDouble("fineAmount");
					returnBook.add(new ReturnBook(returnId,issueId,returnDate,fineAmount));
				}
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return returnBook;
		
	}
	public List<ReturnBook> listReturnBooksWithFine() {
		DBConnection dbConnection=new DBConnection();
		List<ReturnBook> returnBook=new ArrayList<ReturnBook>();
		try {
			Connection connection=dbConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement("select * from BookReturn;");
			ResultSet resultSet=preparedStatement.executeQuery();
			while(resultSet.next()) {
				if(resultSet.getDouble("fineAmount")>0.0) {
					int returnId= resultSet.getInt("returnId");
					int issueId=resultSet.getInt("issueId");
					Date returnDate=resultSet.getDate("returnDate");
					double fineAmount=resultSet.getDouble("fineAmount");
					returnBook.add(new ReturnBook(returnId,issueId,returnDate,fineAmount));
				}
			}
			
		}catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return returnBook;
		
	}
	public Date isIssueBookAvailable(int issueId) {
		Date dueDate=null;
		DBConnection dbconnection=new DBConnection();
		Connection connection;
		try {
			connection = dbconnection.getConnection();
			PreparedStatement preparedstatement=connection.prepareStatement("select * from BookIssue where issueId=?");
			preparedstatement.setInt(1, issueId);
			ResultSet available=preparedstatement.executeQuery();
			if(available.next()) {
				dueDate=available.getDate("dueDate");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return dueDate;
		
	}
	public List<ReturnBook> listAllReturnBooks(){
		DBConnection dbConnection=new DBConnection();
		List<ReturnBook> returnBook=new ArrayList<ReturnBook>();
		try {
			Connection connection=dbConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement("select * from BookReturn;");
			ResultSet resultSet=preparedStatement.executeQuery();
			while(resultSet.next()) {
				int returnId= resultSet.getInt("returnId");
				int issueId=resultSet.getInt("issueId");
				Date returnDate=resultSet.getDate("returnDate");
				double fineAmount=resultSet.getDouble("fineAmount");
				returnBook.add(new ReturnBook(returnId,issueId,returnDate,fineAmount));
				
			}
			
		}catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return returnBook;
		
	}
	

}
