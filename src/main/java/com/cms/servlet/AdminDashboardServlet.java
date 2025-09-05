package com.cms.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.cms.model.Course;
import com.cms.model.User;
import com.cms.model.UserWithRole;
import com.cms.util.DatabaseUtil;

@WebServlet("/adminDashboard")
public class AdminDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // System.out.println("--- AdminDashboardServlet: doGet method started ---");
        
        List<Course> courses = new ArrayList<>();
        List<User> teachers = new ArrayList<>();
        List<UserWithRole> pendingUsers = new ArrayList<>();

        try (Connection conn = DatabaseUtil.getConnection()) {
            
            // Fetch all courses
            String courseSql = "SELECT * FROM courses";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(courseSql)) {
                while (rs.next()) {
                    Course course = new Course();
                    course.setCourseId(rs.getInt("course_id"));
                    course.setCourseName(rs.getString("course_name"));
                    // Assuming you'll add teacherId to Course model later if needed for display
                    course.setTeacherId(rs.getInt("teacher_id")); 
                    courses.add(course);
                }
            }

            // Fetch all teachers
            String teacherSql = "SELECT user_id, username FROM users WHERE role = 'teacher'";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(teacherSql)) {
                while (rs.next()) {
                    User teacher = new User();
                    teacher.setUserId(rs.getInt("user_id"));
                    teacher.setUsername(rs.getString("username"));
                    teachers.add(teacher);
                }
            }
            
            // Fetch all users with a 'pending' status
            // System.out.println("Fetching pending users...");
            String pendingSql = "SELECT user_id, username, email, role FROM users WHERE status = 'pending'";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(pendingSql)) {
                
                while (rs.next()) {
                    // System.out.println("Found a pending user in ResultSet: " + rs.getString("username"));
                    UserWithRole user = new UserWithRole();
                    user.setUserId(rs.getInt("user_id"));
                    user.setUsername(rs.getString("username"));
                    user.setEmail(rs.getString("email"));
                    user.setRole(rs.getString("role"));
                    pendingUsers.add(user);
                }
            }
            
            // System.out.println("Total pending users found: " + pendingUsers.size());

        } catch (SQLException e) {
            // System.out.println("A SQLException occurred!");
            e.printStackTrace();
        }
        
        request.setAttribute("courses", courses);
        request.setAttribute("teachers", teachers);
        request.setAttribute("pendingUsers", pendingUsers);
        
        // System.out.println("Forwarding to adminDashboard.jsp");
        request.getRequestDispatcher("adminDashboard.jsp").forward(request, response);
    }
}