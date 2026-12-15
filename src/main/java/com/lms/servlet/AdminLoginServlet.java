package com.lms.servlet;

import com.lms.service.LoginService;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class AdminLoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws IOException, ServletException {

        // Get login details from Login.jsp
        int adminId = Integer.parseInt(request.getParameter("username"));
        String adminPassword = request.getParameter("password");

        // Login service
        LoginService loginService = new LoginService();

        int isAdminLogined = loginService.login(adminId, adminPassword);

        if (isAdminLogined == 1) {

            // Create session
            HttpSession session = request.getSession();

            // Store admin ID in session
            session.setAttribute("admin", adminId);

            // Success message
            request.setAttribute(
                "successful",
                "Admin login successful."
            );

            // Go to index.jsp
            request.getRequestDispatcher("index.jsp")
                   .forward(request, response);

        } else {

            // Login failed
            request.setAttribute(
                "unSuccessful",
                "Invalid User ID or Password."
            );

            // Return to Login.jsp
            request.getRequestDispatcher("Login.jsp")
                   .forward(request, response);
        }
    }
}