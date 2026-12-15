<%@ page import="java.util.List" %>
	<%@ page import="com.lms.app.Book" %>
		<%@ include file="NavigatorBar.jsp" %>

			<!DOCTYPE html>
			<html>

			<head>
				<meta charset="UTF-8">
				<title>Read All Books In Library</title>

				<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
			</head>

			<body class="bg-light">

				<div class="container mt-5">

					<div class="card shadow">
						<div class="card-header bg-success text-white text-center">
							<h2>Books Details</h2>
						</div>

						<div class="card-body">

							<form action="readAllBook" method="get">

								<% List<Book> booksDetails = (List<Book>) request.getAttribute("allbooks");
										%>
										<% int totalBooks=(booksDetails !=null) ? booksDetails.size() : 0; %>
											<div class="alert alert-info text-center">
												<h5>Total Books in Library: <strong>
														<%= totalBooks %>
													</strong></h5>
											</div>

											<div class="table-responsive">
												<table
													class="table table-bordered table-hover table-striped align-middle text-center">
													<thead class="table-dark">
														<tr>
															<th>Book Id</th>
															<th>Inventory Id</th>
															<th>Department Id</th>
															<th>Title</th>
															<th>Publisher ID</th>
															<th>Author Name</th>
															<th>Book Volume</th>
															<th>Price <i class="fa fa-inr"></i></th>
														</tr>
													</thead>


													<tbody>
														<% if (booksDetails !=null && !booksDetails.isEmpty()) { for
															(Book book : booksDetails) { %>
															<tr>
																<td>
																	<%= book.getBookId() %>
																</td>
																<td>
																	<%= book.getBookInventoryId() %>
																</td>
																<td>
																	<%= book.getDeptId() %>
																</td>
																<td>
																	<%= book.getTitle() %>
																</td>
																<td>
																	<%= book.getPublisherId() %>
																</td>
																<td>
																	<%= book.getAuthorName() %>
																</td>
																<td>
																	<%= book.getVolume() %>
																</td>
																<td><i class="fa fa-inr"></i>
																	<%= book.getPrice() %>
																</td>
															</tr>
															<% } } else { %>
																<tr>
																	<td colspan="8" class="text-center text-danger">
																		No Books Available
																	</td>
																</tr>
																<% } %>
													</tbody>

												</table>
											</div>

							</form>

						</div>
					</div>

				</div>

			</body>

			</html>