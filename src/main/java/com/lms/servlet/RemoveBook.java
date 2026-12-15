package com.lms.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.lms.service.BookService;

@WebServlet("/removeBook")
public class RemoveBook extends HttpServlet {
	
	 protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		 
		 int bookId =Integer.parseInt(request.getParameter("bookId")) ;
		 BookService bookService=new BookService();
		 int isBookIsRemoved=bookService.removeBook(bookId);
		 
		 if(isBookIsRemoved>0) {
			 request.setAttribute("successful", "Book Remove Successfully");
		 } else {
			 request.setAttribute("unSuccessful", "Book Remove Unsuccessfully");
		 }
		 request.getRequestDispatcher("RemoveBook.jsp").forward(request, response);
	 }

}
