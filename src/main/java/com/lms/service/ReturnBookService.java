package com.lms.service;
import com.lms.app.ReturnBook;
import com.lms.dao.ReturnBookDAO;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.TimeUnit;


public class ReturnBookService {
	public ReturnBook returnBook(int issueId) {
		ReturnBookDAO returnBookDAO=new ReturnBookDAO();
		int isBookReturned=0;
		Date dueDate=returnBookDAO.isIssueBookAvailable(issueId);
		Date todayDate=Date.valueOf(LocalDate.now());
		ReturnBook returnBook=new ReturnBook();
		if(dueDate != null) {
			double fineAmount=calculateFineAmount(dueDate, todayDate);
			returnBook.setFineAmount(fineAmount);
			isBookReturned=returnBookDAO.returnBook(issueId,todayDate,fineAmount);
		} else {
			isBookReturned=100;
		}
		returnBook.setReturnDate(dueDate);
		returnBook.setErrorCode(isBookReturned);
		
		return returnBook;
	}
	public List<ReturnBook> listReturnedBooksNoFine() {
		ReturnBookDAO returnBookDAO=new ReturnBookDAO();
		List<ReturnBook> returnBooks=returnBookDAO.listReturnedBooksNoFine();
		return returnBooks;


		
	}
	public List<ReturnBook> listReturnBooksWithFine() {
		ReturnBookDAO returnBookDAO=new ReturnBookDAO();
		List<ReturnBook> returnBooks=returnBookDAO.listReturnBooksWithFine();;
		return returnBooks;
		
	}
	public double calculateFineAmount(Date dueDate, Date todayDate) { 
	    double fineAmount = 0.0; 
	    
	    if (dueDate.before(todayDate)) { 
	        long diffInMillies = Math.abs(todayDate.getTime() - dueDate.getTime());
	        long daysLate = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
	        fineAmount = daysLate * 8.5; 
	    } 
	    
	    return fineAmount; 
	}
	public List<ReturnBook> listAllReturnBooks(){
		ReturnBookDAO returnBookDAO=new ReturnBookDAO();
		List<ReturnBook> returnBooks=returnBookDAO.listAllReturnBooks();
		return returnBooks;
	}

}
