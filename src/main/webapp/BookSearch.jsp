<%@ include file="NavigatorBar.jsp" %>

<!DOCTYPE html>
<html>

<head>
	<meta charset="UTF-8">
	<title>Search Book</title>

	<head>
		<meta charset="UTF-8">
		<title>Book Search</title>

		<!-- Bootstrap CDN -->
		<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

		<style>
			body {
				background-color: #f4f6f9;
			}

			.card {
				border-radius: 12px;
				box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
			}

			h2 {
				font-weight: bold;
				color: #333;
			}
		</style>
	</head>

<body>

	<div class="container mt-5">

		<h2 class="text-center mb-4">Book Search</h2>


		<div class="card p-4 mb-4">
			<form action="searchBook" method="post">
				<div class="row g-3">
					<div class="col-md-6">
						<label class="form-label">Title</label>
						<input type="text" class="form-control" name="title">
					</div>
				</div>
				<div class="text-center mt-4">
					<button type="submit" class="btn btn-primary px-4">Search</button>
					<button type="reset" class="btn btn-secondary px-4">Clear</button>
				</div>
				<% String successful=(String) request.getAttribute("successful"); %>
					<% if(successful !=null) { %>
						<div class="alert alert-success">
							<%= successful %>
						</div>
						<% } %>
						<% String Unsuccessful=(String) request.getAttribute("unSuccessful"); %>
					<% if(Unsuccessful !=null) { %>
						<div class="alert alert-danger">
							<%= Unsuccessful %>
						</div>
						<% } %>
			</form>
		</div>


	</div>

	</div>

</body>

</html>