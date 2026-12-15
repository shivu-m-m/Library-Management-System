<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.lms.app.Publisher" %>
<%@ page import="com.lms.app.Department" %>
<%@ page import="com.lms.app.BookInventory" %>
<%@ include file="NavigatorBar.jsp" %>


<!DOCTYPE html>
<html>

<head>
	<meta charset="UTF-8">
	<title>Add New Book</title>
	<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">
	<div class="container mt-5">
	<div class="card shadow p-4">
        <h2 class="text-center mb-4">Add New Book</h2>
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
		


		<form action="addBook" method="post">
			<div class="mb-3">
			    <label class="form-label">Inventory ID</label>
				<select name="inventoryId" class="form-select">
					<option value="">-- Select Book Inventory ID --</option>

					<% List<BookInventory> inventoryList = (List<BookInventory>) request.getAttribute("inventoryDetails");
							if (inventoryList != null && !inventoryList.isEmpty()) {
							for (BookInventory i : inventoryList) {
							%>
							<option value="<%= i.getInventoryId() %>">
								<%= i.getInventoryTitle() %>
							</option>
							<% } } else { %>
								<option value="">No Inventory available</option>
								<% } %>
				</select>
			</div>
			
			<div class="mb-3">
			 <label class="form-label">Department</label>
				<select name="deptId" class="form-select">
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
			    <label class="form-label">Title</label>
				<input type="text" name="title" class="form-control" placeholder="Enter The Book Title">
			</div>
			
			<div class="mb-3">
			    <label class="form-label">Publisher</label>
				<select name="publisherId" class="form-select">
					<option value="">-- Select Publisher --</option>

					<% List<Publisher> list = (List<Publisher>) request.getAttribute("publisherList");
							if (list != null && !list.isEmpty()) {
							for (Publisher p : list) {
							%>
							<option value="<%= p.getPublisherId() %>">
								<%= p.getPublisherName() %>
							</option>
							<% } } else { %>
								<option value="">No publishers available</option>
								<% } %>

				</select>
			</div>
			
			<div class="mb-3">
			    <label class="form-label">Author Name</label>
				<input type="text" name="authorName" class="form-control" placeholder="Enter Author Name">
			</div>
			
			<div class="mb-3">
			    <label class="form-label">Book Volume</label>
				<input type="number" name="volume" class="form-control" placeholder="Enter Book Volume">
			</div>
			
			<div class="mb-3">
			    <label class="form-label">Price</label>
				<input type="number" name="price" class="form-control" placeholder="Enter Book Price">
			</div>
			
			<div class="text-center">
                <button type="submit" class="btn btn-primary">Add Book</button>
                <button type="reset" class="btn btn-secondary">Clear</button>
            </div>

		</form>
	</div>
	</div>
	


</body>

</html>