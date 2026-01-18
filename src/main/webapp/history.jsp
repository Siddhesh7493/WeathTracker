<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="MyPackage.DBConnection" %>
<!DOCTYPE html>
<html>
<head>
    <link rel="stylesheet" href="style.css">
    <title>WeathTracker - My History</title>
</head>
<body>
    <div class="card" style="width: 90%; max-width: 900px;">
        <% 
            // 1. Get Session Data for Personalized Greeting
            HttpSession sess = request.getSession(false);
            String userName = (sess != null) ? (String) sess.getAttribute("userName") : null;
            Integer userId = (sess != null) ? (Integer) sess.getAttribute("userId") : null;

            if (userId != null) { 
        %>
            <h2>Hey <%= userName %>, here is your search history! 👋</h2>
            
            <table style="width: 100%; border-collapse: collapse; margin-top: 20px; color: white;">
                <thead>
                    <tr style="border-bottom: 2px solid rgba(255,255,255,0.3); text-align: left;">
                        <th style="padding: 10px;">City</th>
                        <th style="padding: 10px;">Temp</th>
                        <th style="padding: 10px;">Condition</th>
                        <th style="padding: 10px;">Date & Time</th>
                        <th style="padding: 10px;">Action</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        try {
                            // 2. Use DBConnection to fetch records for this specific user
                            Connection conn = DBConnection.getConnection();
                            String sql = "SELECT * FROM search_history WHERE user_id = ? ORDER BY search_time DESC";
                            PreparedStatement pst = conn.prepareStatement(sql);
                            pst.setInt(1, userId);
                            ResultSet rs = pst.executeQuery();
                            
                            while(rs.next()) {
                    %>
                    <tr style="border-bottom: 1px solid rgba(255,255,255,0.1);">
                        <td style="padding: 10px;"><%= rs.getString("city") %></td>
                        <td style="padding: 10px;"><%= rs.getInt("temperature") %>°C</td>
                        <td style="padding: 10px;"><%= rs.getString("condition_text") %></td>
                        <td style="padding: 10px; font-size: 0.85rem;"><%= rs.getTimestamp("search_time") %></td>
                        <td style="padding: 10px;">
                            <a href="DeleteHistoryServlet?id=<%= rs.getInt("history_id") %>" 
                               style="color: #ff4b2b; text-decoration: none; font-weight: bold;"
                               onclick="return confirm('Are you sure you want to delete this record?')">Delete</a>
                        </td>
                    </tr>
                    <%
                            }
                        } catch (Exception e) { 
                            out.println("<p>Error loading history: " + e.getMessage() + "</p>");
                        }
                    %>
                </tbody>
            </table>
        <% } else { 
            // Redirect to login if session has expired
            response.sendRedirect("login.html");
        } %>

        <div style="margin-top: 30px;">
            <button onclick="window.location.href='index.jsp'" style="margin-right: 10px;">Back to Search</button>
            <button onclick="window.location.href='LogoutServlet'" style="background: #ff4b2b;">Logout</button>
        </div>
    </div>
</body>
</html>