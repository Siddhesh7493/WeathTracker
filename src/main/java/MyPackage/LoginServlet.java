package MyPackage;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/weather_db", "postgres", "0000");
            
            String sql = "SELECT id FROM users WHERE username=? AND password=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, request.getParameter("username"));
            pst.setString(2, request.getParameter("password"));
            
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                HttpSession session = request.getSession();
                session.setAttribute("userId", rs.getInt("id"));
                session.setAttribute("userName", request.getParameter("username"));
                response.sendRedirect("index.jsp");
            } else {
                response.sendRedirect("login.html?error=invalid");
            }
            conn.close();
        } catch (Exception e) { e.printStackTrace(); }
    }
}