package com.lms.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.lms.service.ReturnBookService;
import com.lms.app.ReturnBook;
import com.lms.app.ReturnBookOperation;

@WebServlet("/returnBook")
public class BookReturn extends HttpServlet {
	protected void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException{
		int issueId=Integer.parseInt(request.getParameter("issueId"));
		
		ReturnBookService returnBookService=new ReturnBookService();
		ReturnBook isBookReturned=returnBookService.returnBook(issueId);
		if (isBookReturned.getErrorCode()==1) {
			 request.setAttribute("successful", "Book Returned Successfully"+" Due Date : "+isBookReturned.getReturnDate()+" Fine Amount : ₹"+isBookReturned.getFineAmount());
			System.out.println("Book Returned Successful.");
			System.out.println("The Due Date Is "+isBookReturned.getReturnDate());
			System.out.println("Fine Amount = "+isBookReturned.getFineAmount());
		} else if(isBookReturned.getErrorCode()==100) {
			request.setAttribute("unSuccessful", "Sorry Issue ID Not Match");
			System.out.println("Sorry Issue ID Not Match.");
		} else {
			request.setAttribute("unSuccessful", "Book Return Unsuccessful");
			System.out.println("Book Return Unsuccessful.");
		}
		
		request.getRequestDispatcher("ReturnBook.jsp").forward(request, response);
	}

}
