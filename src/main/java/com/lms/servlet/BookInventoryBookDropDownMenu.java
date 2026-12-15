package com.lms.servlet;

import java.io.IOException;
import java.util.List;

import com.lms.app.BookInventory;
import com.lms.app.Department;
import com.lms.service.DropDownMenuService;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/BookInventoryDropDownMenuDetails")
public class BookInventoryBookDropDownMenu extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		DropDownMenuService inventoryDetails = new DropDownMenuService();
		List<BookInventory> bookInventories = inventoryDetails.readBookInventoryDetaile();
		for(BookInventory inventory: bookInventories) {
			System.out.println(inventory);
		}
        request.setAttribute("bookInventoryList", bookInventories);

		RequestDispatcher rd = request.getRequestDispatcher("IssueBook.jsp");
		rd.forward(request, response);
		
	
	}

}
