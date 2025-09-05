package com.cms.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.util.DatabaseUtil;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String userType = request.getParameter("userType");

        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            
            String sql = "SELECT * FROM users WHERE username = ? AND password = ? AND role = ? AND status = 'approved'";
            pst = conn.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);
            pst.setString(3, userType);
            
            rs = pst.executeQuery();
            
            if (rs.next()) {
                // User was found, get their ID and role
                int userId = rs.getInt("user_id");
                String role = rs.getString("role");
                
                // Create a session and store user info
                HttpSession session = request.getSession();
                session.setAttribute("userId", userId);
                session.setAttribute("username", username);
                session.setAttribute("role", role);
                
                // Redirect based on role
                switch (role) {
                    case "admin":
                        response.sendRedirect("adminDashboard");
                        break;
                    case "teacher":
                        response.sendRedirect("teacherDashboard"); 
                        break;
                    case "student":
                        response.sendRedirect("studentDashboard");
                        break;
                }
            } else {
                // --- THIS IS THE UPDATED PART ---
                // No user found, or details were wrong. Set an error message.
                HttpSession session = request.getSession();
                session.setAttribute("errorMessage", "Invalid username, password, or role selected.");
                // Redirect back to the login page to display the message
                response.sendRedirect("index.jsp");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            HttpSession session = request.getSession();
            session.setAttribute("errorMessage", "A database error occurred.");
            response.sendRedirect("index.jsp");
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}