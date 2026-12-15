<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Library Management</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">

    <style>
        .navbar, .navbar a, .navbar i {
            color: white !important;
        }

        .dropdown-menu a {
            color: black !important; /* keep dropdown readable */
        }

        .dropdown-menu a:hover {
            background-color: #0d6efd;
            color: white !important;
        }
    </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container-fluid">

        <a class="navbar-brand" href="#">
            <i class="fa-solid fa-book"></i> Library
        </a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav">

                <li class="nav-item">
                    <a class="nav-link active" href="index.jsp">
                        <i class="fa-solid fa-house"></i> Home
                    </a>
                </li>

                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" data-bs-toggle="dropdown">
                        <i class="fa-solid fa-book-open"></i> Book
                    </a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="AddBookDropDownMenuDetails">
                            <i class="fa-solid fa-plus"></i> Add Book
                        </a></li>
                        <li><a class="dropdown-item" href="RemoveBook.jsp">
                            <i class="fa-solid fa-trash"></i> Remove Book
                        </a></li>
                        <li><a class="dropdown-item" href="readAllBook">
                            <i class="fa-solid fa-list"></i> Display All Books
                        </a></li>
                    </ul>
                </li>

                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" data-bs-toggle="dropdown">
                        <i class="fa-solid fa-users"></i> User
                    </a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="AddUserDropDownMenuDetails">
                            <i class="fa-solid fa-user-plus"></i> Add User
                        </a></li>
                        <li><a class="dropdown-item" href="RemoveUser.jsp">
                            <i class="fa-solid fa-user-minus"></i> Remove User
                        </a></li>
                        <li><a class="dropdown-item" href="readAllUser">
                            <i class="fa-solid fa-address-book"></i> Display All Users
                        </a></li>
                    </ul>
                </li>

                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" data-bs-toggle="dropdown">
                        <i class="fa-solid fa-book-reader"></i> Issue Book
                    </a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="BookInventoryDropDownMenuDetails">
                            <i class="fa-solid fa-hand-holding"></i> Issue Book
                        </a></li>
                        <li><a class="dropdown-item" href="readAllIssueBook">
                            <i class="fa-solid fa-list-check"></i> Display All Issued Books
                        </a></li>
                    </ul>
                </li>

                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" data-bs-toggle="dropdown">
                        <i class="fa-solid fa-rotate-left"></i> Return Book
                    </a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="ReturnBook.jsp">
                            <i class="fa-solid fa-undo"></i> Return Book
                        </a></li>
                        <li><a class="dropdown-item" href="readAllReturnBook">
                            <i class="fa-solid fa-clipboard-list"></i> Display All Returned Books
                        </a></li>
                    </ul>
                </li>
                
                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" data-bs-toggle="dropdown">
                        <i class="fa-solid fa-rotate-left"></i> Inventory Records
                    </a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="AddInventoryRecord.jsp">
                            <i class="fa-solid fa-undo"></i> Add Book Inventory
                        </a></li>
                        <li><a class="dropdown-item" href="readAllInventoryRecords">
                            <i class="fa-solid fa-clipboard-list"></i> Display Book Inventory
                        </a></li>
                    </ul>
                </li>

            </ul>
        </div>
    </div>
</nav>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>