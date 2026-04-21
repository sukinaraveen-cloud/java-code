// Main.java
import java.sql.*;

public class Main {
    public static void main(String[] args) throws Exception {
        String username = args[0];
        // SQL Injection vulnerability
        String query = "SELECT * FROM users WHERE name = '" + username + "'";
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/db", "root", "password123");
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query);
        System.out.println("Done");
        // Connection never closed - resource leak
    }
}
