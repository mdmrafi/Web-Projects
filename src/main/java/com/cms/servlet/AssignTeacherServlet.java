package com.cms.servlet;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.cms.util.DatabaseUtil;

@WebServlet("/assignTeacher")
public class AssignTeacherServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int courseId = Integer.parseInt(request.getParameter("courseId"));
        int teacherId = Integer.parseInt(request.getParameter("teacherId"));
        
        try (Connection conn = DatabaseUtil.getConnection()) {
            String sql = "UPDATE courses SET teacher_id = ? WHERE course_id = ?";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, teacherId);
                pst.setInt(2, courseId);
                pst.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("adminDashboard");
    }
}