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
import com.cms.util.DatabaseUtil;

@WebServlet("/approveUser")
public class ApproveUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int userId = Integer.parseInt(request.getParameter("userId"));

        try (Connection conn = DatabaseUtil.getConnection()) {
            String sql = "UPDATE users SET status = 'approved' WHERE user_id = ?";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, userId);
                pst.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        // Redirect back to the admin dashboard to see the updated list
        response.sendRedirect("adminDashboard");
    }
}