<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="NavigatorBar.jsp" %>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add New Inventory Record</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css">
</head>
<body>
<body class="bg-light">
	<div class="container mt-5">
	<div class="card shadow p-4">
        <h2 class="text-center mb-4">Add New Book Inventory</h2>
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
		


		<form action="addBookInventory" method="post">
		    <div class="mb-3">
			    <label class="form-label">Title</label>
				<input type="text" name="title" class="form-control" placeholder="Enter The Book Title">
			</div>
			
			<div class="mb-3">
			    <label class="form-label">Total Count</label>
				<input type="number" name="totalCount" class="form-control" placeholder="Enter Total Count">
			</div>
			
			<div class="mb-3">
			    <label class="form-label">Available Count</label>
				<input type="number" name="availableCount" class="form-control" placeholder="Enter Available Count">
			</div>
			
			<div class="mb-3">
			    <label class="form-label">Book Volume</label>
				<input type="number" name="volume" class="form-control" placeholder="Enter Book Volume">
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