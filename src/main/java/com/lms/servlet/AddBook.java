package com.lms.servlet;

import com.lms.app.BookFunction;

import java.io.IOException;

import com.lms.app.Book;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/addBook")
public class AddBook extends HttpServlet{
	protected void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException {
		int inventoryId=Integer.parseInt(request.getParameter("inventoryId"));
		int deptId=Integer.parseInt(request.getParameter("deptId"));
		String title=request.getParameter("title");
		int publisherId=Integer.parseInt(request.getParameter("publisherId"));
		String authorName=request.getParameter("authorName");
		int volume=Integer.parseInt(request.getParameter("volume"));
		double price=Double.parseDouble(request.getParameter("price"));
		boolean status=true;
		
		Book book=new Book();
		book.setBookInventoryId(inventoryId);
		book.setDeptId(deptId);
		book.setTitle(title);
		book.setPublisherId(publisherId);
		book.setAuthorName(authorName);
		book.setVolume(volume);
		book.setPrice(price);
		book.setBookStatus(status);
		BookFunction bookFunction=new BookFunction();
		int isBookAdded=bookFunction.addNewBook(book);
		
		if(isBookAdded>0) {
			request.setAttribute("successful", "Book Added Successful");
		}else {
			request.setAttribute("unSuccessful", "Book Added Unsuccessfully");
		}
		 request.getRequestDispatcher("AddBook.jsp").forward(request, response);
		
		
	}

}
