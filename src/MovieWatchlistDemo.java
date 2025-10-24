import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class MovieWatchlistDemo extends JFrame {
    private JTextField titleField;
    private JComboBox<String> genreCombo;
    private JComboBox<String> statusCombo;
    private JTable watchlistTable;
    private DefaultTableModel tableModel;
    private List<String[]> mockData;
    private int selectedEntryId = -1;

    public MovieWatchlistDemo() {
        mockData = new ArrayList<>();
        // Add some sample data
        mockData.add(new String[] { "1", "Inception", "Sci-Fi", "Watched" });
        mockData.add(new String[] { "2", "The Matrix", "Action", "Pending" });
        mockData.add(new String[] { "3", "Interstellar", "Drama", "Watched" });

        initializeUI();
        refreshTable();
        System.out.println("✅ Movie Watchlist Demo started successfully!");
    }

    private void initializeUI() {
        setTitle("Movie Watchlist Manager - DEMO VERSION");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        add(createInputPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        setLocationRelativeTo(null);
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Entry Details"));
        panel.setBackground(new Color(240, 248, 255));

        panel.add(new JLabel("Title:"));
        titleField = new JTextField(20);
        panel.add(titleField);

        panel.add(new JLabel("Genre:"));
        String[] genres = { "Action", "Comedy", "Drama", "Horror", "Sci-Fi",
                "Romance", "Thriller", "Documentary", "Animation", "Other" };
        genreCombo = new JComboBox<>(genres);
        panel.add(genreCombo);

        panel.add(new JLabel("Status:"));
        String[] statuses = { "Pending", "Watched" };
        statusCombo = new JComboBox<>(statuses);
        panel.add(statusCombo);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Watchlist"));

        String[] columns = { "ID", "Title", "Genre", "Status" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        watchlistTable = new JTable(tableModel);
        watchlistTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        watchlistTable.setRowHeight(25);
        watchlistTable.getTableHeader().setBackground(new Color(70, 130, 180));
        watchlistTable.getTableHeader().setForeground(Color.WHITE);
        watchlistTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        // Hide ID column
        watchlistTable.getColumnModel().getColumn(0).setMinWidth(0);
        watchlistTable.getColumnModel().getColumn(0).setMaxWidth(0);
        watchlistTable.getColumnModel().getColumn(0).setWidth(0);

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

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panel.setBackground(new Color(245, 245, 245));

        JButton addButton = createStyledButton("Add Entry", new Color(34, 139, 34));
        addButton.addActionListener(e -> addEntry());
        panel.add(addButton);

        JButton updateButton = createStyledButton("Update Selected", new Color(255, 140, 0));
        updateButton.addActionListener(e -> updateEntry());
        panel.add(updateButton);

        JButton deleteButton = createStyledButton("Delete Selected", new Color(220, 20, 60));
        deleteButton.addActionListener(e -> deleteEntry());
        panel.add(deleteButton);

        JButton clearButton = createStyledButton("Clear Fields", new Color(105, 105, 105));
        clearButton.addActionListener(e -> clearFields());
        panel.add(clearButton);

        return panel;
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setPreferredSize(new Dimension(130, 35));
        return button;
    }

    private void addEntry() {
        String title = titleField.getText().trim();
        String genre = genreCombo.getSelectedItem().toString();
        String status = statusCombo.getSelectedItem().toString();

        if (!title.isEmpty()) {
            int newId = mockData.size() + 1;
            mockData.add(new String[] { String.valueOf(newId), title, genre, status });
            refreshTable();
            clearFields();
            JOptionPane.showMessageDialog(this, "Entry added successfully!", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Please enter a title!", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateEntry() {
        if (selectedEntryId == -1) {
            JOptionPane.showMessageDialog(this, "Please select an entry to update!",
                    "Selection Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String title = titleField.getText().trim();
        String genre = genreCombo.getSelectedItem().toString();
        String status = statusCombo.getSelectedItem().toString();

        if (!title.isEmpty()) {
            for (String[] entry : mockData) {
                if (Integer.parseInt(entry[0]) == selectedEntryId) {
                    entry[1] = title;
                    entry[2] = genre;
                    entry[3] = status;
                    break;
                }
            }
            refreshTable();
            clearFields();
            JOptionPane.showMessageDialog(this, "Entry updated successfully!", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void deleteEntry() {
        if (selectedEntryId == -1) {
            JOptionPane.showMessageDialog(this, "Please select an entry to delete!",
                    "Selection Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this entry?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            mockData.removeIf(entry -> Integer.parseInt(entry[0]) == selectedEntryId);
            refreshTable();
            clearFields();
            JOptionPane.showMessageDialog(this, "Entry deleted successfully!", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (String[] entry : mockData) {
            tableModel.addRow(entry);
        }
    }

    private void clearFields() {
        titleField.setText("");
        genreCombo.setSelectedIndex(0);
        statusCombo.setSelectedIndex(0);
        watchlistTable.clearSelection();
        selectedEntryId = -1;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new MovieWatchlistDemo().setVisible(true);
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
}