package com.lms.servlet;

import java.io.IOException;
import java.util.List;

import com.lms.app.BookInventory;
import com.lms.service.BookInventoryService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/readAllInventoryRecords")
public class ReadAllInventoryRecords extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

		BookInventoryService bookInventoryService = new BookInventoryService();
        List<BookInventory> bookInventory = bookInventoryService.listAllInventory();

        request.setAttribute("allInventoryRecords", bookInventory);
        request.getRequestDispatcher("ReadAllInventoryRecords.jsp").forward(request, response);

       
    }

}
