<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Library Login</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            background-color: #f4f6f9;
            min-height: 100vh;
        }

        .login-container {
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .login-card {
            width: 400px;
            border: none;
            border-radius: 10px;
            box-shadow: 0 5px 20px rgba(0, 0, 0, 0.15);
        }

        .library-header {
            background-color: #343a40;
            color: white;
            padding: 25px;
            text-align: center;
            border-radius: 10px 10px 0 0;
        }

        .library-header h2 {
            margin: 0;
            font-weight: 600;
        }

        .library-header p {
            margin: 5px 0 0;
            font-size: 14px;
            color: #ced4da;
        }

        .login-body {
            padding: 30px;
        }

        .btn-login {
            width: 100%;
        }

        .footer-text {
            text-align: center;
            margin-top: 20px;
            font-size: 14px;
            color: #6c757d;
        }
    </style>
</head>

<body>

<div class="container login-container">

    <div class="card login-card">

        <!-- Header -->
        <div class="library-header">
            <h2>📚 Library Management</h2>
            <p>Welcome back! Please login to continue.</p>
        </div>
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

        <!-- Login Form -->
        <div class="login-body">

            <form action="LoginServlet" method="post">

                <!-- Username -->
                <div class="mb-3">
                    <label for="username" class="form-label">
                        Username (Only Numbers)
                    </label>

                    <input type="number"
                           class="form-control"
                           id="username"
       					   name="username"
                           placeholder="Enter Library ID"
                           required>

                </div>

                <!-- Password -->
                <div class="mb-3">
                    <label for="password" class="form-label">
                        Password
                    </label>

                    <input type="password"
                           class="form-control"
                           id="password"
                           name="password"
                           placeholder="Enter password"
                           required>
                </div>

                <!-- Remember Me -->
                <div class="form-check mb-3">
                    <input class="form-check-input"
                           type="checkbox"
                           id="remember"
                           name="remember">

                    <label class="form-check-label" for="remember">
                        Remember me
                    </label>
                </div>

                <!-- Login Button -->
                <button type="submit"
                        class="btn btn-dark btn-login">
                    Login
                </button>

            </form>

        </div>
    </div>

</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>

</body>
</html>
