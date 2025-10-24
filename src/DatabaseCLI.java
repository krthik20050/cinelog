import java.sql.*;
import java.util.Scanner;

/**
 * Command Line Database Interface
 * Interactive tool to manage and search the movie watchlist database
 */
public class DatabaseCLI {
    private static final String SQLITE_URL = "jdbc:sqlite:watchlist.db";
    private Connection conn;
    private Scanner scanner;

    public static void main(String[] args) {
        new DatabaseCLI().run();
    }

    public void run() {
        scanner = new Scanner(System.in);

        if (connectToDatabase()) {
            showMenu();
        } else {
            System.out.println("Failed to connect to database. Exiting.");
        }
    }

    private boolean connectToDatabase() {
        try {
            // Load SQLite JDBC driver explicitly
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection(SQLITE_URL);
            System.out.println("✓ Connected to SQLite database");
            return true;
        } catch (ClassNotFoundException e) {
            System.out.println("✗ SQLite JDBC driver not found: " + e.getMessage());
            return false;
        } catch (SQLException e) {
            System.out.println("✗ Database connection failed: " + e.getMessage());
            return false;
        }
    }

    private void showMenu() {
        while (true) {
            System.out.println("\n=== Movie Watchlist Database CLI ===");
            System.out.println("1. Display all entries");
            System.out.println("2. Search entries");
            System.out.println("3. Add new entry");
            System.out.println("4. Show table structure");
            System.out.println("5. Count entries by status");
            System.out.println("6. Count entries by genre");
            System.out.println("7. Exit");
            System.out.print("Enter your choice (1-7): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    displayAllEntries();
                    break;
                case 2:
                    searchEntries();
                    break;
                case 3:
                    addNewEntry();
                    break;
                case 4:
                    showTableStructure();
                    break;
                case 5:
                    countByStatus();
                    break;
                case 6:
                    countByGenre();
                    break;
                case 7:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void displayAllEntries() {
        System.out.println("\n--- All Watchlist Entries ---");
        String sql = "SELECT * FROM watchlist ORDER BY id";
        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            System.out.printf("%-5s %-40s %-15s %-10s%n", "ID", "Title", "Genre", "Status");
            System.out.println("─".repeat(75));

            int count = 0;
            while (rs.next()) {
                count++;
                System.out.printf("%-5d %-40s %-15s %-10s%n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("status"));
            }
            System.out.println("\nTotal entries: " + count);

        } catch (SQLException e) {
            System.out.println("Error displaying entries: " + e.getMessage());
        }
    }

    private void searchEntries() {
        System.out.print("Enter search term: ");
        String searchTerm = scanner.nextLine();

        System.out.println("\n--- Search Results for: '" + searchTerm + "' ---");
        String sql = "SELECT * FROM watchlist WHERE title LIKE ? OR genre LIKE ? OR status LIKE ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String pattern = "%" + searchTerm + "%";
            pstmt.setString(1, pattern);
            pstmt.setString(2, pattern);
            pstmt.setString(3, pattern);

            ResultSet rs = pstmt.executeQuery();
            System.out.printf("%-5s %-40s %-15s %-10s%n", "ID", "Title", "Genre", "Status");
            System.out.println("─".repeat(75));

            int count = 0;
            while (rs.next()) {
                count++;
                System.out.printf("%-5d %-40s %-15s %-10s%n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("status"));
            }
            System.out.println("\nFound " + count + " matching entries.");

        } catch (SQLException e) {
            System.out.println("Search error: " + e.getMessage());
        }
    }

    private void addNewEntry() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        System.out.print("Enter genre: ");
        String genre = scanner.nextLine();
        System.out.print("Enter status (Pending/Watched): ");
        String status = scanner.nextLine();

        String sql = "INSERT INTO watchlist (title, genre, status) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, genre);
            pstmt.setString(3, status);
            pstmt.executeUpdate();
            System.out.println("✓ Entry added successfully!");
        } catch (SQLException e) {
            System.out.println("Error adding entry: " + e.getMessage());
        }
    }

    private void showTableStructure() {
        System.out.println("\n--- Table Structure ---");
        try {
            DatabaseMetaData metaData = conn.getMetaData();
            ResultSet columns = metaData.getColumns(null, null, "watchlist", null);

            System.out.printf("%-15s %-15s %-10s%n", "Column Name", "Data Type", "Size");
            System.out.println("─".repeat(45));

            while (columns.next()) {
                String columnName = columns.getString("COLUMN_NAME");
                String dataType = columns.getString("TYPE_NAME");
                int columnSize = columns.getInt("COLUMN_SIZE");
                System.out.printf("%-15s %-15s %-10s%n", columnName, dataType,
                        columnSize > 0 ? String.valueOf(columnSize) : "N/A");
            }
        } catch (SQLException e) {
            System.out.println("Error getting table structure: " + e.getMessage());
        }
    }

    private void countByStatus() {
        System.out.println("\n--- Entries by Status ---");
        String sql = "SELECT status, COUNT(*) as count FROM watchlist GROUP BY status";
        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            System.out.printf("%-15s %-10s%n", "Status", "Count");
            System.out.println("─".repeat(30));

            while (rs.next()) {
                System.out.printf("%-15s %-10d%n",
                        rs.getString("status"),
                        rs.getInt("count"));
            }
        } catch (SQLException e) {
            System.out.println("Error counting by status: " + e.getMessage());
        }
    }

    private void countByGenre() {
        System.out.println("\n--- Entries by Genre ---");
        String sql = "SELECT genre, COUNT(*) as count FROM watchlist GROUP BY genre ORDER BY count DESC";
        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            System.out.printf("%-15s %-10s%n", "Genre", "Count");
            System.out.println("─".repeat(30));

            while (rs.next()) {
                System.out.printf("%-15s %-10d%n",
                        rs.getString("genre"),
                        rs.getInt("count"));
            }
        } catch (SQLException e) {
            System.out.println("Error counting by genre: " + e.getMessage());
        }
    }
}