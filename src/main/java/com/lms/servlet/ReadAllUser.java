package com.lms.servlet;

import java.io.IOException;
import java.util.List;

import com.lms.service.UserService;
import com.lms.app.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/readAllUser")
public class ReadAllUser extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<User> userList=null;
		try {
			userList = UserService.listAllUsers();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
       

        request.setAttribute("users", userList);
        request.getRequestDispatcher("ReadAllUser.jsp").forward(request, response);
    }
}