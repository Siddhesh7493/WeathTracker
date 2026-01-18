package MyPackage;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/weather_db", "postgres", "0000");
            
            String sql = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, request.getParameter("username"));
            pst.setString(2, request.getParameter("password"));
            pst.setString(3, request.getParameter("email"));
            
            pst.executeUpdate();
            response.sendRedirect("login.html");
            conn.close();
        } catch (Exception e) { e.printStackTrace(); }
    }
}