<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Course Management System - Register</title>
    <link rel="stylesheet" href="LoginPage.css">
</head>
<body>

    <div class="login-container">
        <form action="register" method="post" class="login-form">
            
            <%-- This block displays any error message sent from the servlet --%>
            <% 
                String errorMessage = (String) session.getAttribute("errorMessage");
                if (errorMessage != null) {
            %>
                <div class="error-message">
                    <%= errorMessage %>
                </div>
            <% 
                session.removeAttribute("errorMessage"); // Clear the message after displaying it
                } 
            %>
            
            <div class="form-header">
                <h1>Create an Account</h1>
            </div>

            <div class="form-group">
                <label for="username">Username:</label>
                <input type="text" id="username" name="username" class="form-control" placeholder="Choose a username" required>
            </div>

            <div class="form-group">
                <label for="email">Email:</label>
                <input type="email" id="email" name="email" class="form-control" placeholder="Enter your email" required>
            </div>

            <div class="form-group">
                <label for="password">Password:</label>
                <input type="password" id="password" name="password" class="form-control" placeholder="At least 6 characters" required>
            </div>

            <div class="form-group">
                <label for="role">Register as:</label>
                <select id="role" name="role" class="form-control">
                    <option value="student" selected>Student</option>
                    <option value="teacher">Teacher</option>
                </select>
            </div>
            <br>
            <button type="submit" class="btn-login">Register</button>

            <div style="text-align: center; margin-top: 20px;">
                <p>Already have an account? <a href="index.jsp">Login here</a></p>
            </div>
        </form>
    </div>

</body>
</html>