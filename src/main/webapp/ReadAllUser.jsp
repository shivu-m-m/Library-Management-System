<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.lms.app.User" %>
<%@ page import="com.lms.app.User.UserType" %>
<%@ page import="com.lms.app.User.UserStatus" %>

<%@ include file="NavigatorBar.jsp" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Users</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

    <h2 class="card-header bg-success text-white text-center">
        <svg xmlns="http://www.w3.org/2000/svg" width="25" height="25"
             fill="currentColor" class="bi bi-person" viewBox="0 0 16 16">
            <path
                d="M8 8a3 3 0 1 0 0-6 3 3 0 0 0 0 6m2-3a2 2 0 1 1-4 0 2 2 0 0 1 4 0m4 8c0 1-1 1-1 1H3s-1 0-1-1 1-4 6-4 6 3 6 4m-1-.004c-.001-.246-.154-.986-.832-1.664C11.516 10.68 10.289 10 8 10s-3.516.68-4.168 1.332c-.678.678-.83 1.418-.832 1.664z" />
        </svg>
        All Users
    </h2>

    <%
        List<User> users = (List<User>) request.getAttribute("users");

        int totalUsers = 0;
        int totalStudents = 0;
        int totalStaff = 0;
        int totalActiveUsers = 0;
        int totalDeactiveUsers = 0;

        if (users != null) {

            totalUsers = users.size();

            for (User user : users) {

                if (user.getUserstatus() == UserStatus.Active) {
                    totalActiveUsers++;
                } else {
                    totalDeactiveUsers++;
                }

                if (user.getType() == UserType.Student) {
                    totalStudents++;
                } else {
                    totalStaff++;
                }
            }
        }
    %>

    <br>

    <div class="container">
        <div class="mb-3 text-center">

            <span class="badge bg-success fs-6 me-3">
                Total Users : <%= totalUsers %>
            </span>

            <span class="badge bg-success fs-6 me-3">
                Total Student Users : <%= totalStudents %>
            </span>

            <span class="badge bg-success fs-6 me-3">
                Total Staff Users : <%= totalStaff %>
            </span>

            <span class="badge bg-success fs-6 me-3">
                Total Active Users : <%= totalActiveUsers %>
            </span>

            <span class="badge bg-danger fs-6">
                Total Deactive Users : <%= totalDeactiveUsers %>
            </span>

        </div>

        <div class="table-responsive">
            <table class="table table-striped table-bordered table-hover">

                <thead class="table-dark">
                    <tr>
                        <th>User ID</th>
                        <th>Name</th>
                        <th>Department ID</th>
                        <th>Phone Number</th>
                        <th>User Type</th>
                        <th>User Status</th>
                    </tr>
                </thead>

                <tbody>

                    <%
                        if (users != null && !users.isEmpty()) {

                            for (User u : users) {
                    %>

                    <tr>
                        <td><%= u.getUserId() %></td>
                        <td><%= u.getName() %></td>
                        <td><%= u.getDeptId() %></td>
                        <td><%= u.getPhoneNumber() %></td>
                        <td><%= u.getType() %></td>
                        <td>
                            <% if (u.getUserstatus() == UserStatus.Active) { %>
                                <span class="badge bg-success">
                                    <%= u.getUserstatus() %>
                                </span>
                            <% } else { %>
                                <span class="badge bg-danger">
                                    <%= u.getUserstatus() %>
                                </span>
                            <% } %>
                        </td>
                    </tr>

                    <%
                            }
                        } else {
                    %>

                    <tr>
                        <td colspan="6" class="text-center text-danger">
                            No Users Found
                        </td>
                    </tr>

                    <%
                        }
                    %>

                </tbody>

            </table>
        </div>
    </div>

</body>
</html>