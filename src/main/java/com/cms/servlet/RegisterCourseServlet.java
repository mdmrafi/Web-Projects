package com.cms.servlet;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.cms.util.DatabaseUtil;

@WebServlet("/registerCourse")
public class RegisterCourseServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        String username = (String) session.getAttribute("username");
        int courseId = Integer.parseInt(request.getParameter("courseId"));
        int studentId = 0;

        try (Connection conn = DatabaseUtil.getConnection()) {
            // Get the student's ID from their username
            String userSql = "SELECT user_id FROM users WHERE username = ?";
            try (PreparedStatement pst = conn.prepareStatement(userSql)) {
                pst.setString(1, username);
                try (ResultSet rs = pst.executeQuery()) {
                    if (rs.next()) {
                        studentId = rs.getInt("user_id");
                    }
                }
            }

            // Insert the new registration record
            if (studentId != 0) {
                String registerSql = "INSERT INTO registrations (student_id, course_id) VALUES (?, ?)";
                try (PreparedStatement pst = conn.prepareStatement(registerSql)) {
                    pst.setInt(1, studentId);
                    pst.setInt(2, courseId);
                    pst.executeUpdate();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("studentDashboard");
    }
}