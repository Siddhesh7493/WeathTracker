package MyPackage;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.net.*;
import java.sql.*;
import java.util.Date;
import java.util.Scanner;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

@WebServlet("/MyServlet")
public class MyServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String apiKey = "7388a087925b31f0ee6d3d28ddd3bc70";
        String city = request.getParameter("city");
        String apiUrl = "https://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=" + apiKey;

        try {
            // API Integration
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            Scanner sc = new Scanner(new InputStreamReader(conn.getInputStream()));
            StringBuilder responseContent = new StringBuilder();
            while (sc.hasNext()) { responseContent.append(sc.nextLine()); }
            sc.close();

            // Parsing JSON
            Gson gson = new Gson();
            JsonObject jsonObject = gson.fromJson(responseContent.toString(), JsonObject.class);

            // Data Extraction
            long dateTimestamp = jsonObject.get("dt").getAsLong() * 1000;
            String date = new Date(dateTimestamp).toString();
            int tempCelsius = (int) (jsonObject.getAsJsonObject("main").get("temp").getAsDouble() - 273.15);
            int humidity = jsonObject.getAsJsonObject("main").get("humidity").getAsInt();
            double windSpeed = jsonObject.getAsJsonObject("wind").get("speed").getAsDouble();
            String condition = jsonObject.getAsJsonArray("weather").get(0).getAsJsonObject().get("main").getAsString();
            String iconCode = jsonObject.getAsJsonArray("weather").get(0).getAsJsonObject().get("icon").getAsString();

            // --- JDBC: SAVE SEARCH TO HISTORY ---
            HttpSession session = request.getSession(false);
            if (session != null && session.getAttribute("userId") != null) {
                int userId = (int) session.getAttribute("userId");
                try {
                    Connection dbConn = DBConnection.getConnection();
                    String sql = "INSERT INTO search_history (user_id, city, temperature, condition_text) VALUES (?, ?, ?, ?)";
                    PreparedStatement pst = dbConn.prepareStatement(sql);
                    pst.setInt(1, userId);
                    pst.setString(2, city);
                    pst.setInt(3, tempCelsius);
                    pst.setString(4, condition);
                    pst.executeUpdate();
                } catch (Exception e) { e.printStackTrace(); }
            }

            // Set Attributes for index.jsp
            request.setAttribute("date", date);
            request.setAttribute("city", city);
            request.setAttribute("temperature", tempCelsius);
            request.setAttribute("weatherCondition", condition);
            request.setAttribute("humidity", humidity);
            request.setAttribute("windSpeed", windSpeed);
            request.setAttribute("iconUrl", "https://openweathermap.org/img/wn/" + iconCode + "@2x.png");

            conn.disconnect();
        } catch (Exception e) {
            request.setAttribute("errorMessage", "City not found!");
        }
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}