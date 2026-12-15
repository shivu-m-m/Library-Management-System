package com.lms.servlet;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;

import com.lms.app.BookIssue;
import com.lms.service.BookIssueServices;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/bookIssue")
public class BookIssueServlet extends HttpServlet{
	protected void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException{
		int inventoryId=Integer.parseInt(request.getParameter("inventoryId"));
		String userId=request.getParameter("userId");
		LocalDate issueDate = LocalDate.now();
		LocalDate dueDate=issueDate.plusDays(14);
		
		BookIssue bookIssue = new BookIssue();
		bookIssue.setBookInventoryId(inventoryId);
		bookIssue.setUserId(userId);
		bookIssue.setIssueDate(Date.valueOf(issueDate));
		bookIssue.setDueDate(Date.valueOf(dueDate));
		
		BookIssueServices issueService = new BookIssueServices();
		int isBookIssued = issueService.issueBook(bookIssue);
		if (isBookIssued == 1) {
		    request.setAttribute("successful", "Book Issued Successfully");
		    System.out.println("Book Issued Successful");
		} else if (isBookIssued == 100) {
		    request.setAttribute("unSuccessful", "Sorry Book is not Available.");
		    System.out.println("Sorry Book is not Available.");
		} else {
		    request.setAttribute("unSuccessful", "Book Issed Unsuccessful");
		    System.out.println("Book Issed Unsuccessful");
		}
		request.getRequestDispatcher("IssueBook.jsp").forward(request, response);
	}

}
