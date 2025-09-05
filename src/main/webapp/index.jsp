<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Course Management System - Login</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
    <link rel="stylesheet" href="LoginPage.css">
</head>
<body>

    <div class="login-container">
        <form action="login" method="post" class="login-form">
            
            <%-- This Java code checks if an error message exists --%>
            <% 
                String errorMessage = (String) session.getAttribute("errorMessage");
                String errorClass = (errorMessage != null) ? "input-error" : "";
            %>

            <div class="form-header">
                <i class="fas fa-graduation-cap"></i>
                <h1>Course Management System</h1>
            </div>

            <div class="form-group">
                <label for="userType">User Option:</label>
                <select id="userType" name="userType" class="form-control <%= errorClass %>">
                    <option value="student" selected>Student</option>
                    <option value="teacher">Teacher</option>
                    <option value="admin">Admin</option>
                </select>
            </div>

            <div class="form-group">
                <label id="usernameLabel" for="username">Student's Username:</label>
                <input type="text" id="usernameInput" name="username" class="form-control <%= errorClass %>" placeholder="Enter Student's Username" required>
            </div>

            <div class="form-group">
                <label for="password">Password:</label>
                <input type="password" id="password" name="password" class="form-control <%= errorClass %>" placeholder="Enter Password" required>
            </div>
            
            <%-- Error Message is now placed here, right before the button --%>
            <% 
                if (errorMessage != null) {
            %>
                <div class="error-message">
                    <%= errorMessage %>
                </div>
            <% 
                session.removeAttribute("errorMessage"); // Clear message after displaying
                } 
            %>

            <button type="submit" class="btn-login">Login</button>

            <div style="text-align: center; margin-top: 20px;">
                <p>Don't have an account? <a href="registration.jsp">Register here</a></p>
            </div>
        </form>
    </div>

    <script src="LoginPage.js"></script>
</body>
</html>