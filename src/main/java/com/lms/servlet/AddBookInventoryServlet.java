package com.lms.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.lms.app.BookInventory;
import com.lms.service.BookInventoryService;

@WebServlet("/addBookInventory")
public class AddBookInventoryServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
		String title=request.getParameter("title");
		int totalCount=Integer.parseInt(request.getParameter("totalCount"));
		int availableCount=Integer.parseInt(request.getParameter("availableCount"));
		int volume=Integer.parseInt(request.getParameter("volume"));
		
		BookInventory bookInventory=new BookInventory();
		bookInventory.setInventoryTitle(title);
		bookInventory.setTotaleCount(totalCount);
		bookInventory.setAvailableCount(availableCount);
		bookInventory.setVolume(volume);
		
		BookInventoryService bookInventoryService=new BookInventoryService();
		int isBookInventoryAdded=bookInventoryService.addNewInventory(bookInventory);
		if(isBookInventoryAdded>0) {
			request.setAttribute("successful", "Inventory Added Successful");
		} else {
			request.setAttribute("unSuccessful", "Inventory Added Unsuccessfully");
		}
		request.getRequestDispatcher("AddInventoryRecord.jsp").forward(request, response);
	}

}
