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
import com.cms.model.UserWithRole;
import com.cms.util.DatabaseUtil;

@WebServlet("/teacherDashboard")
public class TeacherDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null || !"teacher".equals(session.getAttribute("role"))) {
            response.sendRedirect("index.jsp");
            return;
        }

        int teacherId = (int) session.getAttribute("userId");
        List<Course> assignedCourses = new ArrayList<>();
        List<UserWithRole> studentRoster = new ArrayList<>();
        String selectedCourseId = request.getParameter("courseId");

        try (Connection conn = DatabaseUtil.getConnection()) {
            // 1. Fetch all courses assigned to this teacher
            String coursesSql = "SELECT * FROM courses WHERE teacher_id = ?";
            try (PreparedStatement pst = conn.prepareStatement(coursesSql)) {
                pst.setInt(1, teacherId);
                try (ResultSet rs = pst.executeQuery()) {
                    while (rs.next()) {
                        Course course = new Course();
                        course.setCourseId(rs.getInt("course_id"));
                        course.setCourseName(rs.getString("course_name"));
                        assignedCourses.add(course);
                    }
                }
            }

            // 2. If a course was selected, fetch the roster for that course
            if (selectedCourseId != null && !selectedCourseId.isEmpty()) {
                String rosterSql = "SELECT u.user_id, u.username, u.email FROM users u " +
                                   "JOIN registrations r ON u.user_id = r.student_id " +
                                   "WHERE r.course_id = ?";
                try (PreparedStatement pst = conn.prepareStatement(rosterSql)) {
                    pst.setInt(1, Integer.parseInt(selectedCourseId));
                    try (ResultSet rs = pst.executeQuery()) {
                        while (rs.next()) {
                            UserWithRole student = new UserWithRole();
                            student.setUserId(rs.getInt("user_id"));
                            student.setUsername(rs.getString("username"));
                            student.setEmail(rs.getString("email"));
                            studentRoster.add(student);
                        }
                    }
                }
                
                // Also get the name of the selected course to display it
                for(Course c : assignedCourses) {
                    if(c.getCourseId() == Integer.parseInt(selectedCourseId)) {
                        request.setAttribute("selectedCourseName", c.getCourseName());
                        break;
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
            return;
        }

        request.setAttribute("assignedCourses", assignedCourses);
        request.setAttribute("studentRoster", studentRoster);
        request.getRequestDispatcher("teacherDashboard.jsp").forward(request, response);
    }
}