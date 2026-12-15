package com.lms.servlet;

import java.io.IOException;
import com.lms.service.LoginService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request,HttpServletResponse response) {
		int userId=Integer.parseInt(request.getParameter("username"));
		String password=request.getParameter("password");
		
		LoginService loginService=new LoginService();
		int isAdminLogin=loginService.login(userId, password);
		if (isAdminLogin>0) {
			
		} else {
			
		}
		
	}

}
