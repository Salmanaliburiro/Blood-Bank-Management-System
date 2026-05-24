import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/vanguard_blood_bank";
    private static final String USER = "root";
    private static final String PASS = ""; // Apne MySQL ka password yahan likhein agar hai toh

    public static Connection getConnection() throws SQLException {
        try {
            // Register JDBC driver explicitly
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver missing! Add connector JAR file.");
        }
        return DriverManager.getConnection(URL, USER, PASS);
    }
}