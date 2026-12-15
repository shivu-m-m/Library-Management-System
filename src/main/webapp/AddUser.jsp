<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.lms.app.Department" %>
<%@ include file="NavigatorBar.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow p-4">
        <h2 class="text-center mb-4"><svg xmlns="http://www.w3.org/2000/svg" width="25" height="25" fill="currentColor" class="bi bi-person" viewBox="0 0 16 16">
  <path d="M8 8a3 3 0 1 0 0-6 3 3 0 0 0 0 6m2-3a2 2 0 1 1-4 0 2 2 0 0 1 4 0m4 8c0 1-1 1-1 1H3s-1 0-1-1 1-4 6-4 6 3 6 4m-1-.004c-.001-.246-.154-.986-.832-1.664C11.516 10.68 10.289 10 8 10s-3.516.68-4.168 1.332c-.678.678-.83 1.418-.832 1.664z"/>
</svg> Add User</h2>
        <% String successful = (String) request.getAttribute("successful"); %>
<% if(successful != null) { %>
    <div class="alert alert-success">
        <%= successful %>
    </div>
<% } %>
<% String unSuccessful = (String) request.getAttribute("unSuccessful"); %>
<% if(unSuccessful != null) { %>
    <div class="alert alert-danger">
        <%= unSuccessful %>
    </div>
<% } %>

        <form action="addUser" method="post">

            <div class="mb-3">
                <label class="form-label">User ID</label>
                <input type="text" name="userId" class="form-control" placeholder="Enter User ID">
            </div>

            <div class="mb-3">
                <label class="form-label">User Name</label>
                <input type="text" name="name" class="form-control" placeholder="Enter User Name">
            </div>

            <div class="mb-3">
               <label class="form-label">Department</label>
               <select name="deptId" class=form-select>
						<option value="">-- Select Department --</option>

						<% List<Department> deptList = (List<Department>) request.getAttribute("departmentList");
								if (deptList != null && !deptList.isEmpty()) {
								for (Department d : deptList) {
								%>
								<option value="<%= d.getDeptId() %>">
									<%= d.getDeptName() %>
								</option>
								<% } } else { %>
									<option value="">No departments available</option>
									<% } %>
				</select>
            </div>

            <div class="mb-3">
                <label class="form-label">Phone Number</label>
                <input type="number" name="phoneNumber" class="form-control" placeholder="Enter User Phone Number">
            </div>

            <div class="mb-3">
                <label class="form-label">Type</label>
                <select name="type" class="form-control">
                    <option>Student</option>
                    <option>Staff</option>
                </select>
            </div>

            <div class="text-center">
                <button type="submit" class="btn btn-primary">Add User</button>
                <button type="reset" class="btn btn-secondary">Clear</button>
            </div>
            

        </form>
    </div>
</div>

</body>
</html>