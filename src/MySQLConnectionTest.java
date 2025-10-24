import java.sql.*;

public class MySQLConnectionTest {
    public static void main(String[] args) {
        // Test connection parameters
        String DB_URL = "jdbc:mysql://localhost:3306/watchlistdb?useSSL=false&serverTimezone=UTC";
        String DB_USER = "root";
        String DB_PASS = "password";

        System.out.println("Testing MySQL/MariaDB connection...");

        try {
            // Load MySQL/MariaDB JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✓ MySQL JDBC driver loaded successfully");

            // Test connection
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            System.out.println("✓ Connected to MySQL/MariaDB database successfully");

            // Test creating table
            String sql = "CREATE TABLE IF NOT EXISTS test_table (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(255))";
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
            System.out.println("✓ Table creation test successful");

            // Clean up test table
            stmt.execute("DROP TABLE IF EXISTS test_table");
            System.out.println("✓ Cleanup successful");

            conn.close();
            System.out.println("\n✅ All tests passed! Your MySQL/MariaDB setup is ready.");

        } catch (ClassNotFoundException e) {
            System.out
                    .println("❌ MySQL JDBC driver not found. Make sure mysql-connector-j-8.2.0.jar is in lib/ folder");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Database connection failed. Check your MySQL/MariaDB server and settings:");
            System.out.println("   - Is MySQL/MariaDB server running?");
            System.out.println("   - Does database 'watchlistdb' exist?");
            System.out.println("   - Are username/password correct in DatabaseManager.java?");
            System.out.println("\nError details:");
            e.printStackTrace();
        }
    }
}