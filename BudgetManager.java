/**
 * BudgetManager.java
 * 
 * This class manages the budget data including adding, editing, deleting,
 * and retrieving budget entries. It also handles file operations for
 * data persistence.
 * 
 * @author Budget Tracker Application
 * @version 1.0
 * @since 2024
 */

import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class BudgetManager {
    
    // List to store all budget entries
    private List<BudgetEntry> budgetEntries;
    
    // Default filename for data persistence
    private static final String DEFAULT_FILENAME = "budget_data.txt";
    
    /**
     * Constructor initializes the budget entries list
     */
    public BudgetManager() {
        this.budgetEntries = new ArrayList<>();
    }
    
    /**
     * Add a new budget entry to the list
     * 
     * @param entry The BudgetEntry to add
     * @return boolean indicating success
     */
    public boolean addEntry(BudgetEntry entry) {
        if (entry == null) {
            return false;
        }
        
        try {
            budgetEntries.add(entry);
            return true;
        } catch (Exception e) {
            System.err.println("Error adding budget entry: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Update an existing budget entry
     * 
     * @param index The index of the entry to update
     * @param updatedEntry The updated BudgetEntry
     * @return boolean indicating success
     */
    public boolean updateEntry(int index, BudgetEntry updatedEntry) {
        if (index < 0 || index >= budgetEntries.size() || updatedEntry == null) {
            return false;
        }
        
        try {
            budgetEntries.set(index, updatedEntry);
            return true;
        } catch (Exception e) {
            System.err.println("Error updating budget entry: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete a budget entry by index
     * 
     * @param index The index of the entry to delete
     * @return boolean indicating success
     */
    public boolean deleteEntry(int index) {
        if (index < 0 || index >= budgetEntries.size()) {
            return false;
        }
        
        try {
            budgetEntries.remove(index);
            return true;
        } catch (Exception e) {
            System.err.println("Error deleting budget entry: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get all budget entries
     * 
     * @return List of all BudgetEntry objects
     */
    public List<BudgetEntry> getAllEntries() {
        return new ArrayList<>(budgetEntries);
    }
    
    /**
     * Get budget entries within a specific date range
     * 
     * @param startDate The start date of the range
     * @param endDate The end date of the range
     * @return List of BudgetEntry objects within the date range
     */
    public List<BudgetEntry> getEntriesByDateRange(LocalDate startDate, LocalDate endDate) {
        return budgetEntries.stream()
                .filter(entry -> !entry.getDate().isBefore(startDate) && 
                               !entry.getDate().isAfter(endDate))
                .collect(Collectors.toList());
    }
    
    /**
     * Get budget entries by type
     * 
     * @param type The EntryType to filter by
     * @return List of BudgetEntry objects of the specified type
     */
    public List<BudgetEntry> getEntriesByType(BudgetEntry.EntryType type) {
        return budgetEntries.stream()
                .filter(entry -> entry.getType() == type)
                .collect(Collectors.toList());
    }
    
    /**
     * Calculate total amount for a specific entry type
     * 
     * @param type The EntryType to calculate total for
     * @return double total amount
     */
    public double getTotalByType(BudgetEntry.EntryType type) {
        return budgetEntries.stream()
                .filter(entry -> entry.getType() == type)
                .mapToDouble(BudgetEntry::getAmount)
                .sum();
    }
    
    /**
     * Calculate total amount for a specific entry type within date range
     * 
     * @param type The EntryType to calculate total for
     * @param startDate The start date of the range
     * @param endDate The end date of the range
     * @return double total amount
     */
    public double getTotalByTypeAndDateRange(BudgetEntry.EntryType type, 
                                           LocalDate startDate, LocalDate endDate) {
        return budgetEntries.stream()
                .filter(entry -> entry.getType() == type)
                .filter(entry -> !entry.getDate().isBefore(startDate) && 
                               !entry.getDate().isAfter(endDate))
                .mapToDouble(BudgetEntry::getAmount)
                .sum();
    }
    
    /**
     * Calculate net budget (Income - Expenses - Recurring Costs)
     * 
     * @return double net budget amount
     */
    public double getNetBudget() {
        double totalIncome = getTotalByType(BudgetEntry.EntryType.INCOME);
        double totalExpenses = getTotalByType(BudgetEntry.EntryType.EXPENSE);
        double totalRecurring = getTotalByType(BudgetEntry.EntryType.RECURRING);
        
        return totalIncome - totalExpenses - totalRecurring;
    }
    
    /**
     * Calculate net budget for a specific date range
     * 
     * @param startDate The start date of the range
     * @param endDate The end date of the range
     * @return double net budget amount
     */
    public double getNetBudgetByDateRange(LocalDate startDate, LocalDate endDate) {
        double totalIncome = getTotalByTypeAndDateRange(BudgetEntry.EntryType.INCOME, startDate, endDate);
        double totalExpenses = getTotalByTypeAndDateRange(BudgetEntry.EntryType.EXPENSE, startDate, endDate);
        double totalRecurring = getTotalByTypeAndDateRange(BudgetEntry.EntryType.RECURRING, startDate, endDate);
        
        return totalIncome - totalExpenses - totalRecurring;
    }
    
    /**
     * Save budget data to file
     * 
     * @param filename The filename to save to
     * @return boolean indicating success
     */
    public boolean saveToFile(String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            filename = DEFAULT_FILENAME;
        }
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (BudgetEntry entry : budgetEntries) {
                writer.println(entry.toFileString());
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error saving to file: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Load budget data from file
     * 
     * @param filename The filename to load from
     * @return boolean indicating success
     */
    public boolean loadFromFile(String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            filename = DEFAULT_FILENAME;
        }
        
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("File does not exist: " + filename);
            return false;
        }
        
        List<BudgetEntry> loadedEntries = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    try {
                        BudgetEntry entry = BudgetEntry.fromFileString(line);
                        loadedEntries.add(entry);
                    } catch (Exception e) {
                        System.err.println("Error parsing line: " + line + " - " + e.getMessage());
                    }
                }
            }
            
            // Replace current entries with loaded entries
            this.budgetEntries = loadedEntries;
            return true;
            
        } catch (IOException e) {
            System.err.println("Error loading from file: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get the number of budget entries
     * 
     * @return int number of entries
     */
    public int getEntryCount() {
        return budgetEntries.size();
    }
    
    /**
     * Clear all budget entries
     */
    public void clearAllEntries() {
        budgetEntries.clear();
    }
    
    /**
     * Get budget entries sorted by date (newest first)
     * 
     * @return List of BudgetEntry objects sorted by date
     */
    public List<BudgetEntry> getEntriesSortedByDate() {
        return budgetEntries.stream()
                .sorted((e1, e2) -> e2.getDate().compareTo(e1.getDate()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get budget entries sorted by amount (highest first)
     * 
     * @return List of BudgetEntry objects sorted by amount
     */
    public List<BudgetEntry> getEntriesSortedByAmount() {
        return budgetEntries.stream()
                .sorted((e1, e2) -> Double.compare(e2.getAmount(), e1.getAmount()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get unique categories from all entries
     * 
     * @return Set of unique category strings
     */
    public Set<String> getUniqueCategories() {
        return budgetEntries.stream()
                .map(BudgetEntry::getCategory)
                .collect(Collectors.toSet());
    }
    
    /**
     * Get budget summary statistics
     * 
     * @return Map containing summary statistics
     */
    public Map<String, Double> getBudgetSummary() {
        Map<String, Double> summary = new HashMap<>();
        summary.put("Total Income", getTotalByType(BudgetEntry.EntryType.INCOME));
        summary.put("Total Expenses", getTotalByType(BudgetEntry.EntryType.EXPENSE));
        summary.put("Total Recurring", getTotalByType(BudgetEntry.EntryType.RECURRING));
        summary.put("Net Budget", getNetBudget());
        summary.put("Entry Count", (double) getEntryCount());
        
        return summary;
    }
}
