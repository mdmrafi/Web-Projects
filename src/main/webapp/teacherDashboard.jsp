<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.cms.model.Course, com.cms.model.User, com.cms.model.UserWithRole" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Teacher Dashboard</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="teacherDashboard.css">
</head>
<body>
    <div class="main-container">
        <a href="logout" class="logout-link">Logout</a>
        <h1>Teacher Dashboard</h1>
        <p class="welcome-message">Welcome, <%= session.getAttribute("username") %>!</p>
        
        <hr class="divider">

        <div class="courses-section">
            <h2>My Assigned Courses</h2>
            <form action="teacherDashboard" method="get" class="roster-form">
                <div class="form-group">
                    <label for="courseId">Select a course to view its roster:</label>
                    <select name="courseId" class="form-control">
                        <option value="">-- Select Course --</option>
                        <% List<Course> assignedCourses = (List<Course>) request.getAttribute("assignedCourses");
                           if (assignedCourses != null) {
                               for (Course course : assignedCourses) { %>
                                   <option value="<%= course.getCourseId() %>"><%= course.getCourseName() %></option>
                        <%     }
                           } %>
                    </select>
                </div>
                <button type="submit" class="btn-action">View Roster</button>
            </form>
        </div>

        <hr class="divider">

        <div class="courses-section">
            <h2>Student Roster</h2>
            <% String selectedCourseName = (String) request.getAttribute("selectedCourseName");
               if (selectedCourseName != null) { %>
                <p class="roster-title">Showing students for: <strong><%= selectedCourseName %></strong></p>
            <% } %>

            <table class="roster-table">
                <thead>
                    <tr>
                        <th>Student ID</th>
                        <th>Student Username</th>
                        <th>Student Email</th>
                    </tr>
                </thead>
                <tbody>
                    <% List<UserWithRole> studentRoster = (List<UserWithRole>) request.getAttribute("studentRoster");
                       if (studentRoster != null && !studentRoster.isEmpty()) {
                           for (UserWithRole student : studentRoster) { %>
                               <tr>
                                   <td><%= student.getUserId() %></td>
                                   <td><%= student.getUsername() %></td>
                                   <td><%= student.getEmail() %></td>
                               </tr>
                    <%     }
                       } else { %>
                           <tr><td colspan="3">No students enrolled, or no course selected.</td></tr>
                    <%   } %>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>