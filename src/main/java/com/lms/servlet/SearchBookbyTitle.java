package com.lms.servlet;

import java.io.IOException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.lms.app.BookInventory;
import com.lms.service.BookInventoryService;

@WebServlet("/searchBook")
public class SearchBookbyTitle extends HttpServlet {
	protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
		String title=request.getParameter("title");
		
		BookInventoryService bookInventoryService=new BookInventoryService();
		List<BookInventory> searchTitleDetails=bookInventoryService.searchByTitle(title);
		
		if (searchTitleDetails==null) {
			 request.setAttribute("unSuccessful", "Book is Not Available");
		} else {
			String search="";
			for(BookInventory searchDetails: searchTitleDetails) {
				search="Inventory ID : "+searchDetails.getInventoryId()+" Inventory Title : "+searchDetails.getInventoryTitle()+" Total Count : "+searchDetails.getTotaleCount()+" Available Count : "+searchDetails.getAvailableCount()+" Volume : "+searchDetails.getVolume()+"\n";
			}
			request.setAttribute("successful", "Book is Available."+search);
		}
		request.getRequestDispatcher("BookSearch.jsp").forward(request, response);
		
	}

}
