package com.lms.servlet;

import java.io.IOException;
import java.util.List;

import com.lms.service.BookInventoryService;
import com.lms.service.BookIssueServices;
import com.lms.app.BookFunction;
import com.lms.app.BookIssue;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/readAllIssueBook")
public class ReadAllIssueBook extends HttpServlet {
	 protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        BookIssueServices bookIssueServices = new BookIssueServices();
	        List<BookIssue> issuedBooks=null;
			try {
				issuedBooks = bookIssueServices.listAllIssuedBooks();
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

	        request.setAttribute("allIssuebooks", issuedBooks);
	        request.getRequestDispatcher("ReadAllIssueBooks.jsp").forward(request, response);

	       
	    }

}
