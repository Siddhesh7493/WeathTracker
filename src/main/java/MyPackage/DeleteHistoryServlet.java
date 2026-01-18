package MyPackage;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/DeleteHistoryServlet")
public class DeleteHistoryServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String historyId = request.getParameter("id");
        
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "DELETE FROM search_history WHERE history_id = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(historyId));
            
            pst.executeUpdate();
            response.sendRedirect("history.jsp"); // Go back to history page
        } catch (Exception e) { e.printStackTrace(); }
    }
}