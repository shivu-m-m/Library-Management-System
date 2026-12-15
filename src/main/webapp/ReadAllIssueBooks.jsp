<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ page import="java.util.List" %>
		<%@ page import="com.lms.app.BookIssue" %>
			<%@ include file="NavigatorBar.jsp" %>

				<!DOCTYPE html>
				<html>

				<head>
					<meta charset="UTF-8">
					<title>Read All Issue Books</title>

					<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
						rel="stylesheet">
				</head>

				<body class="bg-light">

					<div class="container mt-5">

						<% List<BookIssue> booksIssueDetails = (List<BookIssue>) request.getAttribute("allIssuebooks");

								int totalIssued = 0;
								int totalReturned = 0;
								int totalDue = 0;

								if (booksIssueDetails != null) {
								totalIssued = booksIssueDetails.size();

								for (BookIssue issue : booksIssueDetails) {
								if (issue.isIssueStatus()) {
								totalReturned++;
								} else {
								totalDue++;
								}
								}
								}
								%>

								<div class="card shadow">

									<div class="card-header bg-success text-white text-center">
										<h2>Issued Books Details</h2>
									</div>

									<div class="card-body">

										<!-- Summary Counts -->
										<div class="mb-3 text-center">

											<span class="badge bg-primary fs-6 me-3">
												Total Issued : <%= totalIssued %>
											</span>

											<span class="badge bg-success fs-6 me-3">
												Returned : <%= totalReturned %>
											</span>

											<span class="badge bg-danger fs-6">
												Due : <%= totalDue %>
											</span>

										</div>

										<form action="readAllIssueBook" method="get">

											<div class="table-responsive">

												<table
													class="table table-bordered table-hover table-striped align-middle text-center">

													<thead class="table-dark">
														<tr>
															<th>Issue ID</th>
															<th>Book ID</th>
															<th>User ID</th>
															<th>Issue Date</th>
															<th>Due Date</th>
															<th>Inventory ID</th>
															<th>Status</th>
															<th>Action</th>
														</tr>
													</thead>

													<tbody>

														<% if (booksIssueDetails !=null && !booksIssueDetails.isEmpty())
															{ for (BookIssue bookIssue : booksIssueDetails) { %>

															<tr>
																<td>
																	<%= bookIssue.getIssuedId() %>
																</td>
																<td>
																	<%= bookIssue.getBookId() %>
																</td>
																<td>
																	<%= bookIssue.getUserId() %>
																</td>
																<td>
																	<%= bookIssue.getIssueDate() %>
																</td>
																<td>
																	<%= bookIssue.getDueDate() %>
																</td>
																<td>
																	<%= bookIssue.getBookInventoryId() %>
																</td>

																<% if (bookIssue.isIssueStatus()) { %>

																	<td>
																		<span class="badge bg-success">
																			Returned
																		</span>
																	</td>

																	<td>-</td>

																	<% } else { %>

																		<td>
																			<span class="badge bg-danger">
																				Due
																			</span>
																		</td>

																		<td>
																			<a href="loadReturnBook?issueId=<%= bookIssue.getIssuedId() %>"
																				class="btn btn-warning btn-sm">
																				Return Book
																			</a>
																		</td>

																		<% } %>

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