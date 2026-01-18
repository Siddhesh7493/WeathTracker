package MyPackage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static Connection connection = null;

    public static Connection getConnection() {
        if (connection != null) {
            return connection;
        }
        try {
            // Load PostgreSQL Driver
            Class.forName("org.postgresql.Driver");
            
            // Update 'your_password' with your actual pgAdmin password
            String url = "jdbc:postgresql://localhost:5432/weather_db";
            String user = "postgres";
            String pass = "0000";

            connection = DriverManager.getConnection(url, user, pass);
            System.out.println("PostgreSQL Connection Successful!");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }
}