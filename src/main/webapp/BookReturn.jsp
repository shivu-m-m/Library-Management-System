<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="NavigatorBar.jsp" %>
<%
    String issueId = (String) request.getAttribute("issueId");
%>

	<!DOCTYPE html>
	<html>

	<head>
		<meta charset="UTF-8">
		<title>Returb Book</title>
		<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
	</head>

	<body class="bg-light">

		<div class="container mt-5">
			<div class="card shadow">
				<div class="card-header bg-primary text-white">
					<h4>Return Book</h4>
					</div><br>
					<% String successful=(String) request.getAttribute("successful"); %>
						<% if(successful !=null) { %>
							<div class="alert alert-success">
								<%= successful %>
							</div>
							<% } %>
								<% String unSuccessful=(String) request.getAttribute("unSuccessful"); %>
									<% if(unSuccessful !=null) { %>
										<div class="alert alert-danger">
											<%= unSuccessful %>
										</div>
										<% } %>
				
				<div class="card-body">

					
					<form action="returnBook" method="post">
						<div class="mb-3">
							<label class="form-label">Issue ID</label>
							<input type="text" name="issueId" class="form-control" placeholder="Enter Issue ID" value="<%= issueId %>" readonly required>
						</div>

						<button type="submit" class="btn btn-success">Return Book</button>
					</form>
				</div>
			</div>
		</div>



	</body>

	</html>