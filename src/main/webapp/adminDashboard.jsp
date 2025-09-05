<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.cms.model.User, com.cms.model.Course, com.cms.model.UserWithRole" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="adminDashboard.css">
</head>
<body>
    <div class="main-container">
        <a href="logout" class="logout-link">Logout</a>
        <h1>Admin Dashboard</h1>
        <p class="welcome-message">Welcome, <%= session.getAttribute("username") %>!</p>
        
        <div class="actions-container">
            <div class="form-section">
                <h2>Add New Course</h2>
                <form action="addCourse" method="post">
                    <div class="form-group">
                        <label for="courseName">Course Name:</label>
                        <input type="text" name="courseName" class="form-control" required>
                    </div>
                    <button type="submit" class="btn-action">Add Course</button>    
                </form>
            </div>
    
            <div class="form-section">
                <h2>Assign Teacher to Course</h2>
                <form action="assignTeacher" method="post">
                    <div class="form-group">
                        <label for="courseSearch">Search for Course:</label>
                        <input type="text" id="courseSearch" class="form-control" placeholder="Type to filter courses...">
                    </div>
                    <div class="form-group">
                        <label for="courseId">Select Course:</label>
                        <select name="courseId" id="courseSelect" class="form-control" required>
                            <option value="">-- Select a Course --</option>
                            <% List<Course> courses = (List<Course>) request.getAttribute("courses");
                               List<User> teachers = (List<User>) request.getAttribute("teachers");
                               if (courses != null) {
                                   for (Course course : courses) {
                                       String assignedTeacherName = "Not Assigned";
                                       if (course.getTeacherId() != 0 && teachers != null) {
                                           for (User teacher : teachers) {
                                               if (teacher.getUserId() == course.getTeacherId()) {
                                                   assignedTeacherName = teacher.getUsername();
                                                   break;
                                               }
                                           }
                                       } %>
                                       <option value="<%= course.getCourseId() %>" data-teacher="<%= assignedTeacherName %>">
                                           <%= course.getCourseName() %>
                                       </option>
                            <%     }
                               } %>
                        </select>
                    </div>
                    <div id="current-teacher-info" class="info-box">
                        Currently Assigned: <span>None</span>
                    </div>
                    <div class="form-group">
                        <label for="teacherId">Select New Teacher:</label>
                        <select name="teacherId" class="form-control" required>
                            <option value="">-- Select a Teacher --</option>
                            <% if (teachers != null) { for (User t : teachers) { %>
                               <option value="<%= t.getUserId() %>"><%= t.getUsername() %></option>
                            <% }} %>
                        </select>
                    </div>
                    <button type="submit" class="btn-action">Assign Teacher</button>
                </form>
            </div>
        </div>

        <button id="show-pending-btn" class="btn-action btn-secondary">View Pending Registrations</button>
    </div>

    <div id="pending-requests-container" class="main-container hidden">
        <h2>Pending User Registrations</h2>
        <table class="pending-table">
            <thead>
                <tr>
                    <th>Username</th>
                    <th>Email</th>
                    <th>Role</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <% List<UserWithRole> pendingUsers = (List<UserWithRole>) request.getAttribute("pendingUsers");
                   if (pendingUsers != null && !pendingUsers.isEmpty()) {
                       for (UserWithRole user : pendingUsers) { %>
                           <tr>
                               <td><%= user.getUsername() %></td>
                               <td><%= user.getEmail() %></td>
                               <td><%= user.getRole() %></td>
                               <td>
                                   <form action="approveUser" method="post" style="margin:0;">
                                       <input type="hidden" name="userId" value="<%= user.getUserId() %>">
                                       <button type="submit" class="btn-action btn-approve">Approve</button>
                                   </form>
                               </td>
                           </tr>
                <%     }
                   } else { %>
                       <tr><td colspan="4">No pending registrations.</td></tr>
                <%   } %>
            </tbody>
        </table>
    </div>
    
    <script src="adminDashboard.js"></script>
    <script>
        // ... (your existing search and validation script) ...
    </script>
</body>
</html>