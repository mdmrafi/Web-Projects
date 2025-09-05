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

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");
        
        HttpSession session = request.getSession();

        // 1. Password length validation
        if (password == null || password.length() < 6) {
            session.setAttribute("errorMessage", "Password must be at least 6 characters long.");
            response.sendRedirect("registration.jsp");
            return;
        }

        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            
            // 2. Check if username or email already exists
            String checkSql = "SELECT username, email FROM users WHERE username = ? OR email = ?";
            pst = conn.prepareStatement(checkSql);
            pst.setString(1, username);
            pst.setString(2, email);
            rs = pst.executeQuery();

            if (rs.next()) {
                if (rs.getString("username").equalsIgnoreCase(username)) {
                    session.setAttribute("errorMessage", "This username is already taken. Please choose another.");
                } else if (rs.getString("email").equalsIgnoreCase(email)) {
                    session.setAttribute("errorMessage", "An account with this email already exists.");
                }
                response.sendRedirect("registration.jsp");
                return;
            }
            
            // 3. Calculate the new custom user ID
            int newUserId = 0;
            String maxIdSql = "";
            int startId = 0;
            
            if ("student".equals(role)) {
                startId = 10000;
                maxIdSql = "SELECT MAX(user_id) AS max_id FROM users WHERE user_id >= 10000";
            } else if ("teacher".equals(role)) {
                startId = 100;
                maxIdSql = "SELECT MAX(user_id) AS max_id FROM users WHERE user_id >= 100 AND user_id < 10000";
            } else {
                session.setAttribute("errorMessage", "Invalid role selected.");
                response.sendRedirect("registration.jsp");
                return;
            }

            pst = conn.prepareStatement(maxIdSql);
            rs = pst.executeQuery();
            
            int maxId = 0;
            if (rs.next()) {
                maxId = rs.getInt("max_id");
            }

            newUserId = (maxId == 0) ? startId : maxId + 1;

            // 4. Insert the new user into the database
            String insertSql = "INSERT INTO users (user_id, username, email, password, role, status) VALUES (?, ?, ?, ?, ?, 'pending')";
            pst = conn.prepareStatement(insertSql);
            
            pst.setInt(1, newUserId);
            pst.setString(2, username);
            pst.setString(3, email);
            pst.setString(4, password);
            pst.setString(5, role);

            int rowsAffected = pst.executeUpdate();

            if (rowsAffected > 0) {
                // On successful registration, set a success message and redirect to login
                session.setAttribute("successMessage", "Registration successful! Please wait for admin approval.");
                response.sendRedirect("index.jsp");
            } else {
                session.setAttribute("errorMessage", "Registration failed. Please try again.");
                response.sendRedirect("registration.jsp");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("errorMessage", "A database error occurred. Please try again later.");
            response.sendRedirect("registration.jsp");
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