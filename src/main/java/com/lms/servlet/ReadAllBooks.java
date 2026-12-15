package com.lms.servlet;

import java.io.IOException;
import java.util.List;
import com.lms.app.Book;
import com.lms.app.BookFunction;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/readAllBook")
public class ReadAllBooks extends HttpServlet {
	 protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        BookFunction bookFunction = new BookFunction();
	        List<Book> book = bookFunction.listdAllBooks();

	        request.setAttribute("allbooks", book);
	        request.getRequestDispatcher("ReadAllBooks.jsp").forward(request, response);

	       
	    }

}
