<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.cms.model.Course" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Dashboard</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600&display=swap" rel="stylesheet">
    
    <link rel="stylesheet" href="studentDashboard.css">

</head>
<body>
    <div class="main-container">
        <a href="logout" class="logout-link">Logout</a>
        <h1>Hello, <%= session.getAttribute("username") %>!</h1>
        <p class="welcome-message">Welcome to your dashboard.</p>
        
        <hr class="divider">

        <div class="courses-section">
            <h2>Enrolled Courses List</h2>
            <% List<Course> enrolledCourses = (List<Course>) request.getAttribute("enrolledCourses");
               if (enrolledCourses != null && !enrolledCourses.isEmpty()) { %>
                <div class="course-list">
                    <% for (Course course : enrolledCourses) { %>
                        <div class="course-item">
                            <div class="course-info">
                                <p><strong>Course Name:</strong> <%= course.getCourseName() %></p>
                                <p><strong>Course Teacher:</strong> <%= course.getTeacherName() %></p>
                                <p><strong>Course ID:</strong> <%= course.getCourseId() %></p>
                            </div>
                            <form action="removeCourse" method="post">
                                <input type="hidden" name="courseId" value="<%= course.getCourseId() %>">
                                <button type="submit" class="btn-action btn-remove">Remove</button>
                            </form>
                        </div>
                    <% } %>
                </div>
            <% } else { %>
                <p>You are not enrolled in any courses yet.</p>
            <% } %>
        </div>

        <hr class="divider">

        <div class="courses-section">
            <h2>Available Enrolable Courses</h2>
            <% List<Course> availableCourses = (List<Course>) request.getAttribute("availableCourses");
               if (availableCourses != null && !availableCourses.isEmpty()) { %>
                <div class="course-list">
                    <% for (Course course : availableCourses) { %>
                        <div class="course-item">
                            <div class="course-info">
                                <p><strong>Course Name:</strong> <%= course.getCourseName() %></p>
                                <p><strong>Course Teacher:</strong> <%= course.getTeacherName() %></p>
                                <p><strong>Course ID:</strong> <%= course.getCourseId() %></p>
                            </div>
                            <form action="enrollCourse" method="post">
                                <input type="hidden" name="courseId" value="<%= course.getCourseId() %>">
                                <button type="submit" class="btn-action btn-add">Add Course</button>
                            </form>
                        </div>
                    <% } %>
                </div>
            <% } else { %>
                <p>No new courses available for enrollment.</p>
            <% } %>
        </div>
    </div>
</body>
</html>