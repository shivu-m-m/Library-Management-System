<%@ include file="NavigatorBar.jsp" %>

<!DOCTYPE html>
<html lang="en">

<head>
	<meta charset="UTF-8">
	<title>Remove User</title>

	< <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

	<div class="container mt-5">
		<div class="card shadow-lg p-4 mx-auto" style="max-width: 400px;">

			<h3 class="text-center text-danger mb-4">Remove User</h3>

			<form action="removeUser" method="post" onsubmit="return confirmDelete()">

				<div class="mb-3">
					<label class="form-label">User ID</label>
					<input type="text" name="userId" class="form-control" placeholder="Enter User ID" required>
				</div>

				<div class="d-grid">
					<button type="submit" class="btn btn-danger">Delete User</button>
				</div>

			</form>
		</div>
	</div>

	<script>
		function confirmDelete() {
			return confirm("Are you sure you want to delete this user?");
		}
	</script>

</body>

</html>