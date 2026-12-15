package com.lms.service;

import java.util.List;

import com.lms.app.Book;
import com.lms.dao.BookDAO;

public class BookService {
	public int addBook(Book book) {
		BookDAO bookDAO=new BookDAO();
		int isBookAdded=bookDAO.addBook(book);
		return isBookAdded;
		
	}
	
	public int removeBook(int bookId) {
		BookDAO bookDAO=new BookDAO();
		int isBookRemoved=bookDAO.removeBook(bookId);
		return isBookRemoved;
	}
	public List<Book> listAllBooks(){
		BookDAO bookDAO=new BookDAO();
		List<Book> booksDetails=bookDAO.listAllBooks();
		return booksDetails;
		
	}

}
