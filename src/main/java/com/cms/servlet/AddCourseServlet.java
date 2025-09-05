package com.cms.servlet;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.cms.util.DatabaseUtil;

@WebServlet("/addCourse")
public class AddCourseServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String courseName = request.getParameter("courseName");
        
        try (Connection conn = DatabaseUtil.getConnection()) {
            String sql = "INSERT INTO courses (course_name) VALUES (?)";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, courseName);
                pst.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("adminDashboard");
    }
}