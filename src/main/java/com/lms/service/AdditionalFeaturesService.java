package com.lms.service;

import java.time.LocalDate;
import java.util.List;

import com.lms.app.Book;
import com.lms.app.BookIssue;
import com.lms.app.User;
import com.lms.dao.*;

public class AdditionalFeaturesService {
	public List<Book> searchBookByTitle(String bookTitle) {
		AdditionalFeaturesDAO additionalFeaturesDAO=new AdditionalFeaturesDAO();
		List<Book> bookdetails=additionalFeaturesDAO.searchBookByTitle(bookTitle);
		return bookdetails;
	}
	public List<String> listTeMostBorrowedBook() {
		AdditionalFeaturesDAO additionalFeaturesDAO=new AdditionalFeaturesDAO();
		List<String> borrowdetails=additionalFeaturesDAO.listMostBorrowedBooks();
		return borrowdetails;
	}
	public List<BookIssue> listRangIssuedBooks(LocalDate fromDate,LocalDate toDate ) throws ClassNotFoundException {
		AdditionalFeaturesDAO additionalFeaturesDAO=new AdditionalFeaturesDAO();
		List<BookIssue> fromDateToDateIssuedBooks =additionalFeaturesDAO.listRangIssuedBooks(fromDate, toDate);
		return fromDateToDateIssuedBooks;
			
	}
	public int addUser(List<User> userDetails) throws ClassNotFoundException {
		AdditionalFeaturesDAO additionalFeaturesDAO=new AdditionalFeaturesDAO();
		int isUserAdded=additionalFeaturesDAO.addUsers(userDetails);
		return isUserAdded;
	}

}
