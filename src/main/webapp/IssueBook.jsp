<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.lms.app.BookInventory" %>
<%@ include file="NavigatorBar.jsp" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Issue Books</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            
            font-family: Arial, sans-serif;
        }

        .form-container {
            max-width: 500px;
            margin: 50px auto;
            padding: 30px;
            background: #fff;
            border-radius: 12px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.2);
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
            font-weight: bold;
        }

        .btn-custom {
            width: 100%;
            background-color: #4CAF50;
            color: white;
            font-weight: bold;
        }

        .btn-custom:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>

<div class="container">
    <div class="form-container">
        <h2>Issue Books</h2>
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

        <form action="bookIssue" method="post">
            
            <select name="inventoryId" class="form-select">
					<option value="">-- Select Book Inventory ID --</option>

					<% List<BookInventory> inventoryList = (List<BookInventory>) request.getAttribute("bookInventoryList");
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

            <div class="mb-3">
                <label for="userId" class="form-label">User ID</label>
                <input type="text" id="userId" name="userId" class="form-control" placeholder="Enter User ID">
            </div>


            <button type="submit" class="btn btn-custom">Issue Book</button>
        </form>
    </div>
</div>

</body>
</html>






