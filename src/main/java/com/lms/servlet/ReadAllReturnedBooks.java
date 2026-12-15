package com.lms.servlet;

import java.io.IOException;
import java.util.List;

import com.lms.app.BookIssue;
import com.lms.app.ReturnBook;
import com.lms.service.ReturnBookService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/readAllReturnBook")
public class ReadAllReturnedBooks extends HttpServlet {
	 protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

		 ReturnBookService returnBookService = new ReturnBookService();
	        List<ReturnBook> issuedBooks=null;
			issuedBooks = returnBookService.listAllReturnBooks();
			System.out.println(issuedBooks);

	        request.setAttribute("allReturnBooks", issuedBooks);
	        request.getRequestDispatcher("ReadAllReturnedBooks.jsp").forward(request, response);

	       
	    }

}
