<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="NavigatorBar.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Upload Excel File</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(135deg, #0d6efd, #6610f2);
            height: 100vh;
        }

        .upload-box {
            max-width: 400px;
            margin: auto;
            margin-top: 10%;
            padding: 30px;
            border-radius: 15px;
            background: #ffffff;
            box-shadow: 0 10px 30px rgba(0,0,0,0.2);
            text-align: center;
        }

        .error-msg {
            color: red;
            font-size: 14px;
            display: none;
        }
    </style>

    <script>
        function validateFile() {
            const fileInput = document.getElementById("file");
            const errorMsg = document.getElementById("errorMsg");
            const filePath = fileInput.value;

            if (!filePath.endsWith(".xlsx")) {
                errorMsg.style.display = "block";
                errorMsg.innerText = "Format does not support this file type. Please upload only .xlsx files.";
                fileInput.value = "";
                return false;
            } else {
                errorMsg.style.display = "none";
                return true;
            }
        }
    </script>
</head>
<body>

<div class="container">
    <div class="upload-box">
        <h4>Upload Excel File</h4>

        <%
            String success = (String) request.getAttribute("success");
            if (success != null) {
        %>
            <div class="alert alert-success"><%= success %></div>
        <%
            }
        %>
        <%
            String unSuccess = (String) request.getAttribute("unSuccess");
            if (unSuccess != null) {
        %>
            <div class="alert alert-success"><%= unSuccess %></div>
        <%
            }
        %>

        <form action="userXLSX" method="post" enctype="multipart/form-data">
            
            <div class="mb-3">
                <input type="file" 
                       class="form-control" 
                       id="file"
                       name="file" 
                       accept=".xlsx" 
                       onchange="validateFile()" 
                       required>
            </div>

            <div id="errorMsg" class="error-msg mb-2"></div>

            <button type="submit" class="btn btn-primary w-100">
                Upload File
            </button>
            <a href="XLSXFiles/Student.xlsx" download class="btn"><u>Click hear to Download Templat</u></a>

        </form>
    </div>
</div>
 

</body>
</html>