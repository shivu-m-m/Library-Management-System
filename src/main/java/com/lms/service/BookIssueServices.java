package com.lms.service;
import java.time.LocalDate;
import java.util.List;

import com.lms.app.BookIssue;
import com.lms.dao.BookIssueDAO;

public class BookIssueServices {
	BookIssueDAO issuedDAO=new BookIssueDAO();
	public int issueBook(BookIssue bookIssue) {
		int isBookIssued=0;
		int isBookAvailable=isBookAvailable(bookIssue.getBookInventoryId());
		System.out.println(isBookAvailable);
		if(isBookAvailable==0) {
			isBookIssued= 100;
		}else {
			bookIssue.setBookId(isBookAvailable);
			int isBookissued= issuedDAO.issueBook(bookIssue);
			if(isBookissued>0) {
				isBookIssued=1;
			}
		}
		return isBookIssued;
	}
	public List<BookIssue> listAllIssuedBooks() throws ClassNotFoundException {
		List<BookIssue> issuedBooks=issuedDAO.listAllIssuedBooks();
		return issuedBooks;
			
	}
	public List<BookIssue> listLastWeekIssuedBooks(LocalDate today,LocalDate oneMonthkBack) throws ClassNotFoundException {
		List<BookIssue> oneWeekIssuedBookList =issuedDAO.listLastWeekIssuedBooks(today,oneMonthkBack);
		return oneWeekIssuedBookList;
			
	}
	public List<BookIssue> listOfLastOneMonthIssuedBooks(LocalDate today,LocalDate oneWeekBack ) throws ClassNotFoundException {
		List<BookIssue> oneMonthIssuedBookList =issuedDAO.listOfLastOneMonthIssuedBooks(today,oneWeekBack);
		return oneMonthIssuedBookList;
			
	}
	public  int isBookAvailable(int bookId) {
		return issuedDAO.isBookAvailable(bookId);
		
	}
}
