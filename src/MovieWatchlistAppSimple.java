import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Movie/Series Watchlist Application with Database Support
 * A simplified Java Swing app to manage your entertainment watchlist using
 * SQLite database
 */
public class MovieWatchlistAppSimple extends JFrame {

    // Core components
    private JTextField titleField;
    private JComboBox<String> genreCombo;
    private JComboBox<String> statusCombo;
    private JTable watchlistTable;
    private DefaultTableModel tableModel;
    private DatabaseManager dbManager;
    private int selectedEntryId = -1;

    // Constructor - Initialize the application
    public MovieWatchlistAppSimple() {
        // Initialize database
        dbManager = new DatabaseManager();

        initializeUI();
        refreshTable();
    }

    /**
     * Initialize the user interface
     */
    private void initializeUI() {
        setTitle("Movie/Series Watchlist Manager - Database Edition");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Create main panels
        add(createInputPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        // Center the window on screen
        setLocationRelativeTo(null);
    }

    /**
     * Create the input panel for adding/updating entries
     */
    private JPanel createInputPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Entry Details"));
        panel.setBackground(new Color(240, 248, 255));

        // Title input
        panel.add(new JLabel("Title:"));
        titleField = new JTextField(20);
        panel.add(titleField);

        // Genre dropdown
        panel.add(new JLabel("Genre:"));
        String[] genres = { "Action", "Comedy", "Drama", "Horror", "Sci-Fi",
                "Romance", "Thriller", "Documentary", "Animation", "Other" };
        genreCombo = new JComboBox<>(genres);
        panel.add(genreCombo);

        // Status dropdown
        panel.add(new JLabel("Status:"));
        String[] statuses = { "Pending", "Watched" };
        statusCombo = new JComboBox<>(statuses);
        panel.add(statusCombo);

        return panel;
    }

    /**
     * Create the table panel to display entries
     */
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Watchlist"));

        // Create table with columns
        String[] columns = { "ID", "Title", "Genre", "Status" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };

        watchlistTable = new JTable(tableModel);
        watchlistTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        watchlistTable.setRowHeight(25);
        watchlistTable.getTableHeader().setBackground(new Color(70, 130, 180));
        watchlistTable.getTableHeader().setForeground(Color.WHITE);
        watchlistTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        // Hide ID column but keep it for internal use
        watchlistTable.getColumnModel().getColumn(0).setMinWidth(0);
        watchlistTable.getColumnModel().getColumn(0).setMaxWidth(0);
        watchlistTable.getColumnModel().getColumn(0).setWidth(0);

        // Add mouse listener to populate fields when row is selected
        watchlistTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = watchlistTable.getSelectedRow();
                if (selectedRow != -1) {
                    selectedEntryId = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
                    titleField.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    genreCombo.setSelectedItem(tableModel.getValueAt(selectedRow, 2).toString());
                    statusCombo.setSelectedItem(tableModel.getValueAt(selectedRow, 3).toString());
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(watchlistTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Create the button panel for actions
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panel.setBackground(new Color(245, 245, 245));

        // Add button
        JButton addButton = createStyledButton("Add Entry", new Color(34, 139, 34));
        addButton.addActionListener(e -> addEntry());
        panel.add(addButton);

        // Update button
        JButton updateButton = createStyledButton("Update Selected", new Color(255, 140, 0));
        updateButton.addActionListener(e -> updateEntry());
        panel.add(updateButton);

        // Delete button
        JButton deleteButton = createStyledButton("Delete Selected", new Color(220, 20, 60));
        deleteButton.addActionListener(e -> deleteEntry());
        panel.add(deleteButton);

        // Clear button
        JButton clearButton = createStyledButton("Clear Fields", new Color(105, 105, 105));
        clearButton.addActionListener(e -> clearFields());
        panel.add(clearButton);

        // Refresh button
        JButton refreshButton = createStyledButton("Refresh", new Color(70, 130, 180));
        refreshButton.addActionListener(e -> refreshTable());
        panel.add(refreshButton);

        return panel;
    }

    /**
     * Create a styled button
     */
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setPreferredSize(new Dimension(130, 35));
        return button;
    }

    /**
     * Add a new entry to the watchlist
     */
    private void addEntry() {
        String title = titleField.getText().trim();
        String genre = genreCombo.getSelectedItem().toString();
        String status = statusCombo.getSelectedItem().toString();

        // Validate input
        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a title!",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            dbManager.insertEntry(title, genre, status);
            refreshTable();
            clearFields();
            JOptionPane.showMessageDialog(this, "Entry added successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to add entry: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Update the selected entry
     */
    private void updateEntry() {
        if (selectedEntryId == -1) {
            JOptionPane.showMessageDialog(this, "Please select an entry to update!",
                    "Selection Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String title = titleField.getText().trim();
        String genre = genreCombo.getSelectedItem().toString();
        String status = statusCombo.getSelectedItem().toString();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a title!",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            dbManager.updateEntry(selectedEntryId, title, genre, status);
            refreshTable();
            clearFields();
            JOptionPane.showMessageDialog(this, "Entry updated successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to update entry: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Delete the selected entry
     */
    private void deleteEntry() {
        if (selectedEntryId == -1) {
            JOptionPane.showMessageDialog(this, "Please select an entry to delete!",
                    "Selection Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this entry?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dbManager.deleteEntry(selectedEntryId);
                refreshTable();
                clearFields();
                JOptionPane.showMessageDialog(this, "Entry deleted successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Failed to delete entry: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Refresh the table with current data from database
     */
    private void refreshTable() {
        tableModel.setRowCount(0); // Clear existing rows

        List<String[]> entries = dbManager.getAllEntries();
        for (String[] entry : entries) {
            tableModel.addRow(entry);
        }
    }

    /**
     * Clear all input fields
     */
    private void clearFields() {
        titleField.setText("");
        genreCombo.setSelectedIndex(0);
        statusCombo.setSelectedIndex(0);
        watchlistTable.clearSelection();
        selectedEntryId = -1;
    }

    /**
     * Main method to run the application
     */
    public static void main(String[] args) {
        // Use SwingUtilities to ensure thread safety
        SwingUtilities.invokeLater(() -> {
            try {
                MovieWatchlistAppSimple app = new MovieWatchlistAppSimple();
                app.setVisible(true);
            } catch (Exception e) {
                System.err.println("Error starting application: " + e.getMessage());
                e.printStackTrace();

                // Show error dialog if GUI fails
                JOptionPane.showMessageDialog(null,
                        "Failed to start application. Please ensure MySQL/MariaDB server is running.\n" +
                                "Database: watchlistdb\n" +
                                "Error: " + e.getMessage(),
                        "Database Connection Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
