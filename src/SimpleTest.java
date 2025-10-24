public class SimpleTest {
    public static void main(String[] args) {
        System.out.println("=== Testing Movie Watchlist Application ===");

        try {
            // Test 1: Create database manager
            System.out.println("1. Testing DatabaseManager...");
            DatabaseManager dbManager = new DatabaseManager();
            System.out.println("   ✓ DatabaseManager created successfully");

            // Test 2: Test basic operations
            System.out.println("2. Testing database operations...");
            dbManager.insertEntry("Test Movie", "Action", "Pending");
            System.out.println("   ✓ Insert operation successful");

            // Test 3: Get all entries
            System.out.println("3. Testing data retrieval...");
            var entries = dbManager.getAllEntries();
            System.out.println("   ✓ Found " + entries.size() + " entries");

            // Test 4: Try to create the GUI
            System.out.println("4. Testing GUI creation...");
            MovieWatchlistAppSimple app = new MovieWatchlistAppSimple();
            System.out.println("   ✓ GUI created successfully");

            // Show the application
            app.setVisible(true);
            System.out.println("   ✓ Application displayed!");

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}