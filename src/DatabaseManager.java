import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:watchlist.db";
    private Connection conn;

    public DatabaseManager() {
        connect();
        createTableIfNotExists();
    }

    private void connect() {
        try {
            // Load SQLite JDBC driver explicitly
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection(DB_URL);
            System.out.println("Connected to SQLite database.");
        } catch (ClassNotFoundException e) {
            System.out.println("SQLite JDBC driver not found. Running in offline mode.");
            System.out.println("Make sure sqlite-jdbc-3.46.0.0.jar is in the classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed. Running in offline mode.");
            e.printStackTrace();
        }
    }

    private void createTableIfNotExists() {
        if (conn == null)
            return;
        String sql = "CREATE TABLE IF NOT EXISTS watchlist (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT NOT NULL, genre TEXT NOT NULL, status TEXT NOT NULL)";
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertEntry(String title, String genre, String status) {
        if (conn == null)
            return;
        String sql = "INSERT INTO watchlist (title, genre, status) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, genre);
            pstmt.setString(3, status);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateEntry(int id, String title, String genre, String status) {
        if (conn == null)
            return;
        String sql = "UPDATE watchlist SET title=?, genre=?, status=? WHERE id=?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, genre);
            pstmt.setString(3, status);
            pstmt.setInt(4, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteEntry(int id) {
        if (conn == null)
            return;
        String sql = "DELETE FROM watchlist WHERE id=?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<String[]> getAllEntries() {
        List<String[]> data = new ArrayList<>();
        if (conn == null)
            return data;
        String sql = "SELECT * FROM watchlist";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                data.add(new String[] { String.valueOf(rs.getInt("id")), rs.getString("title"), rs.getString("genre"),
                        rs.getString("status") });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }
}
