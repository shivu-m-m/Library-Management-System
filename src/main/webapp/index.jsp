<!DOCTYPE html>
<html lang="en">

<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	<title>Library Dashboard</title>

	<!-- Bootstrap -->
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

	<!-- Icons -->
	<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">

	<style>
		body {
			background: url('images/GPTK.jpeg') no-repeat center center/cover;
			background-attachment: fixed;
		}


		.header {
			background: linear-gradient(90deg, #1e73be, #6a11cb);
			color: white;
			padding: 25px;
			border-radius: 10px;
			margin-top: 20px;
		}

		.section-title {
			background: #1e73be;
			color: white;
			padding: 10px 15px;
			border-radius: 6px;
			margin-top: 25px;
			font-weight: bold;
		}

		.card-box {
			background: #f8f9fa;
			border-radius: 10px;
			padding: 25px;
			text-align: center;
			box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
		}

		.card-box i {
			font-size: 30px;
			margin-bottom: 10px;
		}

		.btn-custom {
			width: 100%;
			border-radius: 6px;
		}

		.card-box:hover {
			transform: translateY(-5px);
			transition: 0.3s;
		}

		.hero {
			background: linear-gradient(to right, #0d6efd, #6610f2);
			color: white;
			padding: 50px;
			border-radius: 10px;
		}

		.footer {
			background: #34495e;
			color: white;
			text-align: center;
			padding: 15px;
			margin-top: 40px;
			border-radius: 8px;
			font-size: 14px;
		}
	</style>
</head>



<body>


	<div class="container">

		<!-- Header -->
		<div class="hero text-center mb-5 d-flex align-items-center justify-content-between">

			<div class="d-flex align-items-center">
				<img src="images/GOVTLogo.png" alt="GOVT Logo" width="100">
			</div>


			<div>
				<h3>Government Polytechnic, Kudligi</h3>
				<h3>Department of Collegiate and Technical Education</h3>
				<h1><i class="bi bi-book"></i> Library Management System</h1>
			</div>


			<div class="d-flex align-items-center">
				<img src="images/GPTKLogo2.png" alt="GPTK Logo" width="100">
			</div>
		</div>






		<!-- ISSUE BOOK -->
		<div class="section-title"><i class="bi bi-arrow-right-circle"></i> Issue Book</div>
		<div class="row mt-3 g-4">
			<div class="col-md-6">
				<div class="card-box">
					<i class="bi bi-bookmark-plus text-warning"></i>
					<h5>Issue Book</h5>
					<a href="BookInventoryDropDownMenuDetails" class="btn btn-primary btn-custom">Open</a>
				</div>
			</div>

			<div class="col-md-6">
				<div class="card-box">
					<i class="bi bi-list-check text-success"></i>
					<h5>Display Issued Books</h5>
					<a href="readAllIssueBook" class="btn btn-success btn-custom">Open</a>
				</div>
			</div>
		</div>

		<!-- RETURN BOOK -->
		<div class="section-title"><i class="bi bi-arrow-left-circle"></i> Return Book</div>
		<div class="row mt-3 g-4">
			<div class="col-md-6">
				<div class="card-box">
					<i class="bi bi-arrow-return-left text-primary"></i>
					<h5>Return Book</h5>
					<a href="ReturnBook.jsp" class="btn btn-primary btn-custom">Open</a>
				</div>
			</div>

			<div class="col-md-6">
				<div class="card-box">
					<i class="bi bi-folder-check text-success"></i>
					<h5>Display Returned Books</h5>
					<a href="readAllReturnBook" class="btn btn-success btn-custom">Open</a>
				</div>
			</div>
		</div>



		<div class="section-title"><i class="bi bi-journal"></i> Book Management</div>
		<div class="row mt-3 g-4">
			<div class="col-md-4">
				<div class="card-box">
					<i class="bi bi-plus-circle text-primary"></i>
					<h5>Add Book</h5>
					<a href="AddBookDropDownMenuDetails" class="btn btn-primary btn-custom">Open</a>
				</div>
			</div>

			<div class="col-md-4">
				<div class="card-box">
					<i class="bi bi-trash text-danger"></i>
					<h5>Remove Book</h5>
					<a href="RemoveBook.jsp" class="btn btn-danger btn-custom">Open</a>
				</div>
			</div>

			<div class="col-md-4">
				<div class="card-box">
					<i class="bi bi-list text-success"></i>
					<h5>Display Books</h5>
					<a href="readAllBook" class="btn btn-success btn-custom">Open</a>
				</div>
			</div>
		</div>

		<!-- USER MANAGEMENT -->
		<div class="section-title"><i class="bi bi-people"></i> User Management</div>
		<div class="row mt-3 g-4">
			<div class="col-md-3">
				<div class="card-box">
					<i class="bi bi-person-plus text-primary"></i>
					<h5>Add User</h5>
					<a href="AddUserDropDownMenuDetails" class="btn btn-primary btn-custom">Open</a>
				</div>
			</div>

			<div class="col-md-3">
				<div class="card-box">
					<i class="bi bi-person-dash text-danger"></i>
					<h5>Remove User</h5>
					<a href="RemoveUser.jsp" class="btn btn-danger btn-custom">Open</a>
				</div>
			</div>

			<div class="col-md-3">
				<div class="card-box">
					<i class="bi bi-people-fill text-success"></i>
					<h5>Display Users</h5>
					<a href="readAllUser" class="btn btn-success btn-custom">Open</a>
				</div>
			</div>

			<div class="col-md-3">
				<div class="card-box">
					<i class="bi bi-file-earmark-excel text-warning"></i>
					<h5>Add via Excel</h5>
					<a href="UserXLSX.jsp" class="btn btn-warning btn-custom">Open</a>
				</div>
			</div>
		</div>



		<!-- INVENTORY -->
		<div class="section-title"><i class="bi bi-box"></i> Inventory Records</div>
		<div class="row mt-3 g-4">
			<div class="col-md-6">
				<div class="card-box">
					<i class="bi bi-plus-square text-primary"></i>
					<h5>Add Inventory</h5>
					<a href="AddInventoryRecord.jsp" class="btn btn-primary btn-custom">Open</a>
				</div>
			</div>

			<div class="col-md-6">
				<div class="card-box">
					<i class="bi bi-archive text-success"></i>
					<h5>Display Inventory</h5>
					<a href="readAllInventoryRecords" class="btn btn-success btn-custom">Open</a>
				</div>
			</div>
		</div>

	</div>

	<footer class="footer">
		<p>© 2026 Government Polytechnic, Kudligi - 174 | Library Management System</p>
		<p>Developed by Dept. of Cyber Physical Systems and Security</p>
		<p>Designed by FOUR FORCES Team</p>
	</footer>

</body>

</html>