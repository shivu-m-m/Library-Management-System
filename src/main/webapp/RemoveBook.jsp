<%@ include file="NavigatorBar.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Remove Book</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<body class="bg-light">
 
        <h2 class="text-center mb-4">Remove Book</h2>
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

<div class="container mt-5">
    <div class="card shadow-lg p-4 mx-auto" style="max-width: 400px;">
        
        <h3 class="text-center text-danger mb-4">Remove Book</h3>

        <form action="removeBook" method="post" onsubmit="return confirmDelete()">
            
            <div class="mb-3">
                <label class="form-label">Book ID</label>
                <input type="text" name="bookId" class="form-control" placeholder="Enter Book ID" required>
            </div>

            <div class="d-grid">
                <button type="submit" class="btn btn-danger">Remove Book</button>
            </div>

        </form>
    </div>
</div>


<script>
function confirmDelete() {
    return confirm("Are you sure you want to delete this Book?");
}
</script>

</body>

</body>
</html>