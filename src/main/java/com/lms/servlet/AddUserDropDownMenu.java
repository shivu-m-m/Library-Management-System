package com.lms.servlet;

import java.io.IOException;
import java.util.List;
import com.lms.app.Department;
import com.lms.service.DropDownMenuService;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddUserDropDownMenuDetails")
public class AddUserDropDownMenu extends HttpServlet{
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		DropDownMenuService departmentService = new DropDownMenuService();
        List<Department> departmentList = departmentService.readDeptDetaile();
        request.setAttribute("departmentList", departmentList);

		RequestDispatcher rd = request.getRequestDispatcher("AddUser.jsp");
		rd.forward(request, response);
		
	
	}

}
