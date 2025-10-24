import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Database Explorer - Utility to search and display database tables
 */
public class DatabaseExplorer {
    private static final String SQLITE_URL = "jdbc:sqlite:watchlist.db";
    private static final String MYSQL_URL = "jdbc:mysql://localhost:3306/watchlistdb?useSSL=false&serverTimezone=UTC";
    private static final String MYSQL_USER = "root";
    private static final String MYSQL_PASS = "password";

    public static void main(String[] args) {
        DatabaseExplorer explorer = new DatabaseExplorer();

        System.out.println("=== Database Explorer ===");
        System.out.println("Trying SQLite connection...");
        explorer.exploreSQLite();

        System.out.println("\nTrying MySQL connection...");
        explorer.exploreMySQL();
    }

    public void exploreSQLite() {
        try {
            // Load SQLite JDBC driver explicitly
            Class.forName("org.sqlite.JDBC");
            try (Connection conn = DriverManager.getConnection(SQLITE_URL)) {
                System.out.println("✓ Connected to SQLite database");
                displayTables(conn, "SQLite");
                displayWatchlistData(conn);
            }
        } catch (ClassNotFoundException e) {
            System.out.println("✗ SQLite JDBC driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("✗ SQLite connection failed: " + e.getMessage());
        }
    }

    public void exploreMySQL() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASS)) {
                System.out.println("✓ Connected to MySQL database");
                displayTables(conn, "MySQL");
                displayWatchlistData(conn);
            }
        } catch (Exception e) {
            System.out.println("✗ MySQL connection failed: " + e.getMessage());
        }
    }

    private void displayTables(Connection conn, String dbType) {
        System.out.println("\n--- Tables in " + dbType + " Database ---");
        try {
            DatabaseMetaData metaData = conn.getMetaData();
            ResultSet tables = metaData.getTables(null, null, "%", new String[] { "TABLE" });

            boolean hasTable = false;
            while (tables.next()) {
                hasTable = true;
                String tableName = tables.getString("TABLE_NAME");
                System.out.println("📋 Table: " + tableName);
                displayTableStructure(conn, tableName);
            }

            if (!hasTable) {
                System.out.println("No tables found.");
            }
        } catch (SQLException e) {
            System.out.println("Error getting tables: " + e.getMessage());
        }
    }

    private void displayTableStructure(Connection conn, String tableName) {
        try {
            DatabaseMetaData metaData = conn.getMetaData();
            ResultSet columns = metaData.getColumns(null, null, tableName, null);

            System.out.println("   Columns:");
            while (columns.next()) {
                String columnName = columns.getString("COLUMN_NAME");
                String dataType = columns.getString("TYPE_NAME");
                int columnSize = columns.getInt("COLUMN_SIZE");
                System.out.println("   - " + columnName + " (" + dataType +
                        (columnSize > 0 ? ", " + columnSize : "") + ")");
            }
        } catch (SQLException e) {
            System.out.println("   Error getting columns: " + e.getMessage());
        }
    }

    private void displayWatchlistData(Connection conn) {
        System.out.println("\n--- Watchlist Data ---");
        String sql = "SELECT * FROM watchlist";
        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            System.out.printf("%-5s %-30s %-15s %-10s%n", "ID", "Title", "Genre", "Status");
            System.out.println("─".repeat(65));

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("%-5d %-30s %-15s %-10s%n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("status"));
            }

            if (!hasData) {
                System.out.println("No data found in watchlist table.");
            }
        } catch (SQLException e) {
            System.out.println("Table 'watchlist' not found or error: " + e.getMessage());
        }
    }

    // Search functionality
    public void searchWatchlist(Connection conn, String searchTerm) {
        System.out.println("\n--- Search Results for: " + searchTerm + " ---");
        String sql = "SELECT * FROM watchlist WHERE title LIKE ? OR genre LIKE ? OR status LIKE ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String pattern = "%" + searchTerm + "%";
            pstmt.setString(1, pattern);
            pstmt.setString(2, pattern);
            pstmt.setString(3, pattern);

            ResultSet rs = pstmt.executeQuery();
            System.out.printf("%-5s %-30s %-15s %-10s%n", "ID", "Title", "Genre", "Status");
            System.out.println("─".repeat(65));

            boolean hasResults = false;
            while (rs.next()) {
                hasResults = true;
                System.out.printf("%-5d %-30s %-15s %-10s%n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("status"));
            }

            if (!hasResults) {
                System.out.println("No results found for: " + searchTerm);
            }
        } catch (SQLException e) {
            System.out.println("Search error: " + e.getMessage());
        }
    }
}