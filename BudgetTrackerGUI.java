/**
 * BudgetTrackerGUI.java
 * 
 * This class provides the main graphical user interface for the Budget Tracker
 * application. It includes forms for adding/editing entries, displaying data,
 * and managing file operations.
 * 
 * @author Budget Tracker Application
 * @version 1.0
 * @since 2024
 */

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

public class BudgetTrackerGUI extends JFrame {
    
    // Core components
    private BudgetManager budgetManager;
    private JTable budgetTable;
    private DefaultTableModel tableModel;
    private JTextField dateField;
    private JTextField descriptionField;
    private JTextField amountField;
    private JComboBox<String> typeComboBox;
    private JComboBox<String> categoryComboBox;
    private JTextField startDateField;
    private JTextField endDateField;
    private JLabel totalIncomeLabel;
    private JLabel totalExpenseLabel;
    private JLabel totalRecurringLabel;
    private JLabel netBudgetLabel;
    
    // Date formatter for display
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    /**
     * Constructor initializes the GUI components and layout
     */
    public BudgetTrackerGUI() {
        this.budgetManager = new BudgetManager();
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadInitialData();
    }
    
    /**
     * Initialize all GUI components
     */
    private void initializeComponents() {
        // Initialize table model with column headers
        String[] columnNames = {"Date", "Description", "Amount", "Type", "Category"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only for display
            }
        };
        
        // Initialize table
        budgetTable = new JTable(tableModel);
        budgetTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        budgetTable.getTableHeader().setReorderingAllowed(false);
        
        // Initialize input fields
        dateField = new JTextField(LocalDate.now().format(dateFormatter));
        descriptionField = new JTextField(20);
        amountField = new JTextField(10);
        
        // Initialize combo boxes
        typeComboBox = new JComboBox<>(new String[]{"Income", "Expense", "Recurring Cost"});
        categoryComboBox = new JComboBox<>(new String[]{"General", "Food", "Transportation", 
                                                        "Entertainment", "Utilities", "Healthcare", 
                                                        "Education", "Shopping", "Other"});
        
        // Initialize date range fields
        startDateField = new JTextField(LocalDate.now().minusMonths(1).format(dateFormatter));
        endDateField = new JTextField(LocalDate.now().format(dateFormatter));
        
        // Initialize summary labels
        totalIncomeLabel = new JLabel("$0.00");
        totalExpenseLabel = new JLabel("$0.00");
        totalRecurringLabel = new JLabel("$0.00");
        netBudgetLabel = new JLabel("$0.00");
        
        // Style the summary labels
        Font boldFont = new Font(Font.SANS_SERIF, Font.BOLD, 12);
        totalIncomeLabel.setFont(boldFont);
        totalExpenseLabel.setFont(boldFont);
        totalRecurringLabel.setFont(boldFont);
        netBudgetLabel.setFont(boldFont);
    }
    
    /**
     * Setup the main layout of the application
     */
    private void setupLayout() {
        setTitle("Budget Tracker Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Create main panels
        JPanel inputPanel = createInputPanel();
        JPanel tablePanel = createTablePanel();
        JPanel summaryPanel = createSummaryPanel();
        JPanel buttonPanel = createButtonPanel();
        JPanel filterPanel = createFilterPanel();
        
        // Add panels to main frame
        add(inputPanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);
        add(summaryPanel, BorderLayout.SOUTH);
        
        // Create a side panel for filters and buttons
        JPanel sidePanel = new JPanel(new BorderLayout());
        sidePanel.add(filterPanel, BorderLayout.NORTH);
        sidePanel.add(buttonPanel, BorderLayout.SOUTH);
        add(sidePanel, BorderLayout.EAST);
        
        // Set window properties
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);
    }
    
    /**
     * Create the input panel for adding/editing entries
     */
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Add/Edit Budget Entry"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Date field
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Date:"), gbc);
        gbc.gridx = 1;
        panel.add(dateField, gbc);
        
        // Description field
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        panel.add(descriptionField, gbc);
        
        // Amount field
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Amount:"), gbc);
        gbc.gridx = 1;
        panel.add(amountField, gbc);
        
        // Type combo box
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Type:"), gbc);
        gbc.gridx = 1;
        panel.add(typeComboBox, gbc);
        
        // Category combo box
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Category:"), gbc);
        gbc.gridx = 1;
        panel.add(categoryComboBox, gbc);
        
        return panel;
    }
    
    /**
     * Create the table panel for displaying budget entries
     */
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Budget Entries"));
        
        JScrollPane scrollPane = new JScrollPane(budgetTable);
        scrollPane.setPreferredSize(new Dimension(600, 400));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Create the summary panel showing totals
     */
    private JPanel createSummaryPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 4, 10, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Budget Summary"));
        
        panel.add(new JLabel("Total Income:"));
        panel.add(totalIncomeLabel);
        panel.add(new JLabel("Total Expenses:"));
        panel.add(totalExpenseLabel);
        panel.add(new JLabel("Total Recurring:"));
        panel.add(totalRecurringLabel);
        panel.add(new JLabel("Net Budget:"));
        panel.add(netBudgetLabel);
        
        return panel;
    }
    
    /**
     * Create the filter panel for date range filtering
     */
    private JPanel createFilterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Date Range Filter"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Start date
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Start Date:"), gbc);
        gbc.gridx = 1;
        panel.add(startDateField, gbc);
        
        // End date
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("End Date:"), gbc);
        gbc.gridx = 1;
        panel.add(endDateField, gbc);
        
        return panel;
    }
    
    /**
     * Create the button panel with action buttons
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(8, 1, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Actions"));
        
        JButton addButton = new JButton("Add Entry");
        JButton editButton = new JButton("Edit Entry");
        JButton deleteButton = new JButton("Delete Entry");
        JButton filterButton = new JButton("Filter by Date");
        JButton showAllButton = new JButton("Show All");
        JButton saveButton = new JButton("Save to File");
        JButton loadButton = new JButton("Load from File");
        JButton clearButton = new JButton("Clear All");
        
        // Add action listeners
        addButton.addActionListener(e -> addEntry());
        editButton.addActionListener(e -> editEntry());
        deleteButton.addActionListener(e -> deleteEntry());
        filterButton.addActionListener(e -> filterByDateRange());
        showAllButton.addActionListener(e -> showAllEntries());
        saveButton.addActionListener(e -> saveToFile());
        loadButton.addActionListener(e -> loadFromFile());
        clearButton.addActionListener(e -> clearAllEntries());
        
        panel.add(addButton);
        panel.add(editButton);
        panel.add(deleteButton);
        panel.add(filterButton);
        panel.add(showAllButton);
        panel.add(saveButton);
        panel.add(loadButton);
        panel.add(clearButton);
        
        return panel;
    }
    
    /**
     * Setup event handlers for the application
     */
    private void setupEventHandlers() {
        // Add double-click listener to table for editing
        budgetTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    editEntry();
                }
            }
        });
    }
    
    /**
     * Load initial data and refresh display
     */
    private void loadInitialData() {
        refreshTable();
        updateSummary();
    }
    
    /**
     * Add a new budget entry
     */
    private void addEntry() {
        try {
            // Validate input
            if (!validateInput()) {
                return;
            }
            
            // Create new entry
            LocalDate date = LocalDate.parse(dateField.getText(), dateFormatter);
            String description = descriptionField.getText().trim();
            double amount = Double.parseDouble(amountField.getText());
            BudgetEntry.EntryType type = getEntryTypeFromString((String) typeComboBox.getSelectedItem());
            String category = (String) categoryComboBox.getSelectedItem();
            
            BudgetEntry entry = new BudgetEntry(date, description, amount, type, category);
            
            // Add to manager
            if (budgetManager.addEntry(entry)) {
                refreshTable();
                updateSummary();
                clearInputFields();
                JOptionPane.showMessageDialog(this, "Entry added successfully!", 
                                            "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add entry!", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error adding entry: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Edit the selected budget entry
     */
    private void editEntry() {
        int selectedRow = budgetTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an entry to edit!", 
                                        "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // Get the selected entry
            List<BudgetEntry> entries = budgetManager.getAllEntries();
            BudgetEntry selectedEntry = entries.get(selectedRow);
            
            // Populate input fields with selected entry data
            dateField.setText(selectedEntry.getDate().format(dateFormatter));
            descriptionField.setText(selectedEntry.getDescription());
            amountField.setText(String.valueOf(selectedEntry.getAmount()));
            typeComboBox.setSelectedItem(selectedEntry.getType().toString());
            categoryComboBox.setSelectedItem(selectedEntry.getCategory());
            
            // Show edit dialog
            int result = JOptionPane.showConfirmDialog(this, 
                "Edit the entry details and click OK to save changes.", 
                "Edit Entry", JOptionPane.OK_CANCEL_OPTION);
            
            if (result == JOptionPane.OK_OPTION) {
                // Validate input
                if (!validateInput()) {
                    return;
                }
                
                // Create updated entry
                LocalDate date = LocalDate.parse(dateField.getText(), dateFormatter);
                String description = descriptionField.getText().trim();
                double amount = Double.parseDouble(amountField.getText());
                BudgetEntry.EntryType type = getEntryTypeFromString((String) typeComboBox.getSelectedItem());
                String category = (String) categoryComboBox.getSelectedItem();
                
                BudgetEntry updatedEntry = new BudgetEntry(date, description, amount, type, category);
                
                // Update in manager
                if (budgetManager.updateEntry(selectedRow, updatedEntry)) {
                    refreshTable();
                    updateSummary();
                    clearInputFields();
                    JOptionPane.showMessageDialog(this, "Entry updated successfully!", 
                                                "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update entry!", 
                                                "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error editing entry: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Delete the selected budget entry
     */
    private void deleteEntry() {
        int selectedRow = budgetTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an entry to delete!", 
                                        "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int result = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this entry?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            if (budgetManager.deleteEntry(selectedRow)) {
                refreshTable();
                updateSummary();
                JOptionPane.showMessageDialog(this, "Entry deleted successfully!", 
                                            "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete entry!", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Filter entries by date range
     */
    private void filterByDateRange() {
        try {
            LocalDate startDate = LocalDate.parse(startDateField.getText(), dateFormatter);
            LocalDate endDate = LocalDate.parse(endDateField.getText(), dateFormatter);
            
            if (startDate.isAfter(endDate)) {
                JOptionPane.showMessageDialog(this, "Start date cannot be after end date!", 
                                            "Invalid Date Range", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            List<BudgetEntry> filteredEntries = budgetManager.getEntriesByDateRange(startDate, endDate);
            displayEntries(filteredEntries);
            updateSummaryForDateRange(startDate, endDate);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error filtering entries: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Show all entries
     */
    private void showAllEntries() {
        refreshTable();
        updateSummary();
    }
    
    /**
     * Save data to file
     */
    private void saveToFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Budget Data");
        fileChooser.setSelectedFile(new java.io.File("budget_data.txt"));
        
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String filename = fileChooser.getSelectedFile().getAbsolutePath();
            if (budgetManager.saveToFile(filename)) {
                JOptionPane.showMessageDialog(this, "Data saved successfully to: " + filename, 
                                            "Save Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save data!", 
                                            "Save Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Load data from file
     */
    private void loadFromFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Load Budget Data");
        
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String filename = fileChooser.getSelectedFile().getAbsolutePath();
            if (budgetManager.loadFromFile(filename)) {
                refreshTable();
                updateSummary();
                JOptionPane.showMessageDialog(this, "Data loaded successfully from: " + filename, 
                                            "Load Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to load data!", 
                                            "Load Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Clear all entries
     */
    private void clearAllEntries() {
        int result = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to clear all entries? This action cannot be undone!", 
            "Confirm Clear All", JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            budgetManager.clearAllEntries();
            refreshTable();
            updateSummary();
            JOptionPane.showMessageDialog(this, "All entries cleared!", 
                                        "Clear Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Validate input fields
     */
    private boolean validateInput() {
        // Validate date
        try {
            LocalDate.parse(dateField.getText(), dateFormatter);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid date (yyyy-MM-dd)!", 
                                        "Invalid Date", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Validate description
        if (descriptionField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a description!", 
                                        "Missing Description", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Validate amount
        try {
            double amount = Double.parseDouble(amountField.getText());
            if (amount < 0) {
                JOptionPane.showMessageDialog(this, "Amount cannot be negative!", 
                                            "Invalid Amount", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount!", 
                                        "Invalid Amount", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    /**
     * Clear input fields
     */
    private void clearInputFields() {
        dateField.setText(LocalDate.now().format(dateFormatter));
        descriptionField.setText("");
        amountField.setText("");
        typeComboBox.setSelectedIndex(0);
        categoryComboBox.setSelectedIndex(0);
    }
    
    /**
     * Refresh the table with current data
     */
    private void refreshTable() {
        displayEntries(budgetManager.getAllEntries());
    }
    
    /**
     * Display entries in the table
     */
    private void displayEntries(List<BudgetEntry> entries) {
        tableModel.setRowCount(0);
        for (BudgetEntry entry : entries) {
            Object[] row = {
                entry.getDate().format(dateFormatter),
                entry.getDescription(),
                String.format("$%.2f", entry.getAmount()),
                entry.getType().toString(),
                entry.getCategory()
            };
            tableModel.addRow(row);
        }
    }
    
    /**
     * Update summary labels
     */
    private void updateSummary() {
        double totalIncome = budgetManager.getTotalByType(BudgetEntry.EntryType.INCOME);
        double totalExpense = budgetManager.getTotalByType(BudgetEntry.EntryType.EXPENSE);
        double totalRecurring = budgetManager.getTotalByType(BudgetEntry.EntryType.RECURRING);
        double netBudget = budgetManager.getNetBudget();
        
        totalIncomeLabel.setText(String.format("$%.2f", totalIncome));
        totalExpenseLabel.setText(String.format("$%.2f", totalExpense));
        totalRecurringLabel.setText(String.format("$%.2f", totalRecurring));
        netBudgetLabel.setText(String.format("$%.2f", netBudget));
    }
    
    /**
     * Update summary labels for date range
     */
    private void updateSummaryForDateRange(LocalDate startDate, LocalDate endDate) {
        double totalIncome = budgetManager.getTotalByTypeAndDateRange(BudgetEntry.EntryType.INCOME, startDate, endDate);
        double totalExpense = budgetManager.getTotalByTypeAndDateRange(BudgetEntry.EntryType.EXPENSE, startDate, endDate);
        double totalRecurring = budgetManager.getTotalByTypeAndDateRange(BudgetEntry.EntryType.RECURRING, startDate, endDate);
        double netBudget = budgetManager.getNetBudgetByDateRange(startDate, endDate);
        
        totalIncomeLabel.setText(String.format("$%.2f", totalIncome));
        totalExpenseLabel.setText(String.format("$%.2f", totalExpense));
        totalRecurringLabel.setText(String.format("$%.2f", totalRecurring));
        netBudgetLabel.setText(String.format("$%.2f", netBudget));
    }
    
    /**
     * Convert string to EntryType enum
     */
    private BudgetEntry.EntryType getEntryTypeFromString(String typeString) {
        switch (typeString) {
            case "Income":
                return BudgetEntry.EntryType.INCOME;
            case "Expense":
                return BudgetEntry.EntryType.EXPENSE;
            case "Recurring Cost":
                return BudgetEntry.EntryType.RECURRING;
            default:
                return BudgetEntry.EntryType.EXPENSE;
        }
    }
    
    /**
     * Main method to start the application
     */
    public static void main(String[] args) {
        // Create and show the GUI
        SwingUtilities.invokeLater(() -> {
            new BudgetTrackerGUI().setVisible(true);
        });
    }
}
