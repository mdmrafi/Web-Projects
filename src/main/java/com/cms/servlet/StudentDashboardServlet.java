package com.cms.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.model.Course;
import com.cms.util.DatabaseUtil;

@WebServlet("/studentDashboard")
public class StudentDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null || !"student".equals(session.getAttribute("role"))) {
            response.sendRedirect("index.jsp"); // Redirect unauthorized access
            return;
        }

        int studentId = (int) session.getAttribute("userId");
        List<Course> enrolledCourses = new ArrayList<>();
        List<Course> availableCourses = new ArrayList<>();

        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseUtil.getConnection();

            // 1. Fetch Enrolled Courses for the student
            String enrolledSql = "SELECT c.course_id, c.course_name, c.teacher_id, u.username AS teacher_name " +
                                 "FROM courses c " +
                                 "JOIN registrations r ON c.course_id = r.course_id " +
                                 "LEFT JOIN users u ON c.teacher_id = u.user_id " + // Get teacher's name
                                 "WHERE r.student_id = ?";
            pst = conn.prepareStatement(enrolledSql);
            pst.setInt(1, studentId);
            rs = pst.executeQuery();

            while (rs.next()) {
                Course course = new Course();
                course.setCourseId(rs.getInt("course_id"));
                course.setCourseName(rs.getString("course_name"));
                course.setTeacherId(rs.getInt("teacher_id"));
                course.setTeacherName(rs.getString("teacher_name") != null ? rs.getString("teacher_name") : "Not Assigned");
                enrolledCourses.add(course);
            }
            rs.close(); // Close this ResultSet
            pst.close(); // Close this PreparedStatement

            // 2. Fetch Available Courses (not enrolled by this student)
            String availableSql = "SELECT c.course_id, c.course_name, c.teacher_id, u.username AS teacher_name " +
                                  "FROM courses c " +
                                  "LEFT JOIN users u ON c.teacher_id = u.user_id " + // Get teacher's name
                                  "WHERE c.course_id NOT IN (SELECT course_id FROM registrations WHERE student_id = ?)";
            pst = conn.prepareStatement(availableSql);
            pst.setInt(1, studentId);
            rs = pst.executeQuery();

            while (rs.next()) {
                Course course = new Course();
                course.setCourseId(rs.getInt("course_id"));
                course.setCourseName(rs.getString("course_name"));
                course.setTeacherId(rs.getInt("teacher_id"));
                course.setTeacherName(rs.getString("teacher_name") != null ? rs.getString("teacher_name") : "Not Assigned");
                availableCourses.add(course);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            // Redirect to error page or display an error message
            response.sendRedirect("error.jsp");
            return;
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        request.setAttribute("enrolledCourses", enrolledCourses);
        request.setAttribute("availableCourses", availableCourses);
        request.getRequestDispatcher("studentDashboard.jsp").forward(request, response);
    }
}