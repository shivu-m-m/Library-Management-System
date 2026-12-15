package com.lms.servlet;

import java.io.IOException;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
                         throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);

        String requestURI = req.getRequestURI();
        String contextPath = req.getContextPath();

        boolean loggedIn =
                session != null &&
                session.getAttribute("admin") != null;

        boolean loginPage =
                requestURI.equals(contextPath + "/Login.jsp");

        boolean loginServlet =
                requestURI.equals(contextPath + "/LoginServlet");

        if (loggedIn || loginPage || loginServlet) {

            chain.doFilter(request, response);

        } else {

            res.sendRedirect(contextPath + "/Login.jsp");
        }
    }
}