package com.lms.servlet;

import java.io.IOException;
import java.sql.SQLException;

import com.lms.service.UserService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/removeUser")
public class RemoveUser extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String userId = request.getParameter("userId");

        UserService userService = new UserService();
        int isUserRemoved = 0;

        
			try {
				isUserRemoved = userService.deactiveUser(userId);
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

        if (isUserRemoved > 0) {
            response.getWriter().println("User Removed Successfully");
        } else {
            response.getWriter().println("User Removal Failed");
        }
    }
}