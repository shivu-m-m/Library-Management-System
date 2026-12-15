package com.lms.servlet;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.lms.app.Department;
import com.lms.app.Publisher;
import com.lms.app.BookInventory;
import com.lms.service.DropDownMenuService;
import com.lms.service.BookInventoryService;

@WebServlet("/AddBookDropDownMenuDetails")
public class AddBookDropDownMenu extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		DropDownMenuService publisherServise=new DropDownMenuService();
		List<Publisher> publisherdetails=publisherServise.readAllPublishers();
		request.setAttribute("publisherList", publisherdetails);
		
		DropDownMenuService departmentService = new DropDownMenuService();
        List<Department> departmentList = departmentService.readDeptDetaile();
        request.setAttribute("departmentList", departmentList);
        
        BookInventoryService bookInventoryService=new BookInventoryService();
        List<BookInventory> inventoryList=bookInventoryService.listAllInventory();
        request.setAttribute("inventoryDetails", inventoryList);

		RequestDispatcher rd = request.getRequestDispatcher("AddBook.jsp");
		rd.forward(request, response);
		
	
	}

}
