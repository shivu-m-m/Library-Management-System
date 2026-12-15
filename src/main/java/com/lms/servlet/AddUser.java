package com.lms.servlet;
import java.io.IOException;
import java.sql.SQLException;

import com.lms.app.User;
import com.lms.app.UserFunction;
import com.lms.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/addUser")
public class AddUser extends HttpServlet {
	protected void doPost(HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		String userId=request.getParameter("userId");
		String name=request.getParameter("name");
		int deptId=Integer.parseInt(request.getParameter("deptId"));
		long phoneNumber=Long.parseLong(request.getParameter("phoneNumber"));
		String typeParam=request.getParameter("type");
		
		User user=new User();
		user.setUserId(userId);
		user.setName(name);
		user.setDeptId(deptId);
		user.setPhoneNumber(phoneNumber);
		user.setType(typeParam);
		UserService userservice=new UserService();
		int isUserAdded = 0;
		try {
			isUserAdded = userservice.addUser(user);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		if(isUserAdded == 0) {
		    request.setAttribute("unSuccessful", "User Added Unsuccessfully");
		} else if(isUserAdded==100) {
			request.setAttribute("unSuccessful", "User already Existing."+"  User Added Unsuccessfully.User ID : "+userId+" , Name : "+name+".");
		}
		else {
		    request.setAttribute("successful", "User Added Successful");
		}
		request.getRequestDispatcher("AddUser.jsp").forward(request, response);
	}
}