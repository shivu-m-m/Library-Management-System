<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ page import="java.util.List" %>
		<%@ page import="com.lms.app.ReturnBook" %>
			<%@ include file="NavigatorBar.jsp" %>


				<!DOCTYPE html>
				<html>

				<head>
					<meta charset="UTF-8">
					<title>Read All Returned Books</title>
					<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
						rel="stylesheet">
				</head>

				<body class="bg-light">

					<div class="container mt-5">
						<% List<ReturnBook> bookReturnDetails = (List<ReturnBook>) request.getAttribute("allReturnBooks");
								int totalReturnedWithFineAmount = 0;
								int totalReturned = 0;
								int totalReturnWithOutFineAmount = 0;

								if (bookReturnDetails != null) {
								totalReturned = bookReturnDetails.size();

								for (ReturnBook returnBook : bookReturnDetails) {
								if (returnBook.getFineAmount()>0) {
								totalReturnedWithFineAmount++;
								} else {
								totalReturnWithOutFineAmount++;
								}
								}
								}
								%>

								<div class="card shadow">
									<div class="card-header bg-success text-white text-center">
										<h2>Books Details</h2>
									</div>

									<div class="card-body">
										<div class="mb-3 text-center">

											<span class="badge bg-success fs-6 me-3">
												Total Returned Books : <%= totalReturned %>
											</span>

											<span class="badge bg-primary fs-6 me-3">
												Returned Books With Fine Amount : <%= totalReturnedWithFineAmount %>
											</span>

											<span class="badge bg-primary fs-6 me-3">
												Returned Books Witnout Fine Amount : <%= totalReturnWithOutFineAmount %>
											</span>

										</div>

										<form action="readAllReturnBook" method="get">




											<div class="table-responsive">
												<table
													class="table table-bordered table-hover table-striped align-middle text-center">
													<thead class="table-dark">
														<tr>
															<th>Return ID</th>
															<th>Issue ID</th>
															<th>Return Date</th>
															<th>Fine Amount</th>
														</tr>
													</thead>

													<tbody>
														<% if (bookReturnDetails !=null && !bookReturnDetails.isEmpty())
															{ for (ReturnBook bookReturn : bookReturnDetails) { %>
															<tr>
																<td>
																	<%= bookReturn.getReturnId() %>
																</td>
																<td>
																	<%= bookReturn. getIssueId() %>
																</td>
																<td>
																	<%= bookReturn. getReturnDate() %>
																</td>
																<td>
																	<%= bookReturn.getFineAmount() %>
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