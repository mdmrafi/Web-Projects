package com.cms.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.util.DatabaseUtil;

@WebServlet("/enrollCourse")
public class EnrollCourseServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null || !"student".equals(session.getAttribute("role"))) {
            response.sendRedirect("index.jsp"); // Redirect unauthorized access
            return;
        }

        int studentId = (int) session.getAttribute("userId");
        int courseId = Integer.parseInt(request.getParameter("courseId"));

        Connection conn = null;
        PreparedStatement pst = null;

        try {
            conn = DatabaseUtil.getConnection();
            String sql = "INSERT INTO registrations (student_id, course_id) VALUES (?, ?)";
            pst = conn.prepareStatement(sql);
            pst.setInt(1, studentId);
            pst.setInt(2, courseId);
            pst.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            // Handle duplicate entry error specifically if needed, otherwise general error page
            if (e.getSQLState().equals("23000")) { // SQLState for duplicate entry
                System.out.println("Student already enrolled in this course.");
            }
            response.sendRedirect("error.jsp");
            return;
        } finally {
            try {
                if (pst != null) pst.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        response.sendRedirect("studentDashboard"); // Redirect back to dashboard to refresh list
    }
}