<%@ page import="java.util.List" %>
	<%@ page import="com.lms.app.BookInventory" %>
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

							<form action="readAllInventoryRecords" method="get">

								<% List<BookInventory> inventoryDetails = (List<BookInventory>)
										request.getAttribute("allInventoryRecords");
										%>
										<% int totalBooks=(inventoryDetails !=null) ? inventoryDetails.size() : 0; %>
											<div class="alert alert-info text-center">
												<h5>Total Book Inventorys in Library: <strong>
														<%= totalBooks %>
													</strong></h5>
											</div>

											<div class="table-responsive">
												<table
													class="table table-bordered table-hover table-striped align-middle text-center">
													<thead class="table-dark">
														<tr>
															<th>Book Inventory Id</th>
															<th>Title</th>
															<th>Total Count</th>
															<th>Available Count</th>
															<th>Book Volume</th>
														</tr>
													</thead>

													<tbody>
														<% if (inventoryDetails !=null && !inventoryDetails.isEmpty()) {
															for (BookInventory bookInventory : inventoryDetails) { %>
															<tr>
																<td>
																	<%= bookInventory.getInventoryId() %>
																</td>
																<td>
																	<%= bookInventory.getInventoryTitle() %>
																</td>
																<td>
																	<%= bookInventory.getTotaleCount() %>
																</td>
																<td>
																	<%= bookInventory.getAvailableCount() %>
																</td>
																<td>
																	<%= bookInventory.getVolume() %>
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