// File: DBUtil.java
import java.sql.*;

public class DBUtil {
    // JDBC URL (this is the correct way, not the .jar path)
    private static final String URL = "jdbc:mysql://localhost:3306/bankdb"; 
    private static final String USER = "root"; // your MySQL username
    private static final String PASS = "Dhanashree@2004"; // your MySQL password

    public static Connection getConnection() {
        try {
            // Load MySQL JDBC Driver (optional in newer versions, but safe to include)
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
