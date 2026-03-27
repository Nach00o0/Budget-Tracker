/**
 * BudgetEntry.java
 * 
 * This class represents a single budget entry containing information about
 * income, expenses, or recurring costs with associated dates.
 * 
 * @author Budget Tracker Application
 * @version 1.0
 * @since 2024
 */

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class BudgetEntry {
    
    // Private fields to store budget entry data
    private LocalDate date;
    private String description;
    private double amount;
    private EntryType type;
    private String category;
    
    /**
     * Enum to define the type of budget entry
     */
    public enum EntryType {
        INCOME("Income"),
        EXPENSE("Expense"),
        RECURRING("Recurring Cost");
        
        private final String displayName;
        
        EntryType(String displayName) {
            this.displayName = displayName;
        }
        
        @Override
        public String toString() {
            return displayName;
        }
    }
    
    /**
     * Default constructor
     */
    public BudgetEntry() {
        this.date = LocalDate.now();
        this.description = "";
        this.amount = 0.0;
        this.type = EntryType.EXPENSE;
        this.category = "General";
    }
    
    /**
     * Parameterized constructor
     * 
     * @param date The date of the budget entry
     * @param description Description of the entry
     * @param amount The monetary amount
     * @param type The type of entry (Income, Expense, Recurring)
     * @param category The category of the entry
     */
    public BudgetEntry(LocalDate date, String description, double amount, EntryType type, String category) {
        this.date = date;
        this.description = description;
        this.amount = amount;
        this.type = type;
        this.category = category;
    }
    
    // Getter and Setter methods for all fields
    
    /**
     * Get the date of the budget entry
     * @return LocalDate object representing the entry date
     */
    public LocalDate getDate() {
        return date;
    }
    
    /**
     * Set the date of the budget entry
     * @param date The date to set
     */
    public void setDate(LocalDate date) {
        this.date = date;
    }
    
    /**
     * Get the description of the budget entry
     * @return String description
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Set the description of the budget entry
     * @param description The description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Get the amount of the budget entry
     * @return double amount
     */
    public double getAmount() {
        return amount;
    }
    
    /**
     * Set the amount of the budget entry
     * @param amount The amount to set
     */
    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    /**
     * Get the type of the budget entry
     * @return EntryType enum value
     */
    public EntryType getType() {
        return type;
    }
    
    /**
     * Set the type of the budget entry
     * @param type The EntryType to set
     */
    public void setType(EntryType type) {
        this.type = type;
    }
    
    /**
     * Get the category of the budget entry
     * @return String category
     */
    public String getCategory() {
        return category;
    }
    
    /**
     * Set the category of the budget entry
     * @param category The category to set
     */
    public void setCategory(String category) {
        this.category = category;
    }
    
    /**
     * Convert the budget entry to a string format for file storage
     * @return String representation of the entry
     */
    public String toFileString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return String.format("%s|%s|%.2f|%s|%s", 
                           date.format(formatter), 
                           description, 
                           amount, 
                           type.name(), 
                           category);
    }
    
    /**
     * Create a BudgetEntry from a string format (for file loading)
     * @param line The string line from file
     * @return BudgetEntry object
     */
    public static BudgetEntry fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 5) {
            throw new IllegalArgumentException("Invalid file format");
        }
        
        LocalDate date = LocalDate.parse(parts[0]);
        String description = parts[1];
        double amount = Double.parseDouble(parts[2]);
        EntryType type = EntryType.valueOf(parts[3]);
        String category = parts[4];
        
        return new BudgetEntry(date, description, amount, type, category);
    }
    
    /**
     * Override toString method for display purposes
     * @return String representation of the budget entry
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        return String.format("%s - %s: $%.2f (%s) [%s]", 
                           date.format(formatter), 
                           description, 
                           amount, 
                           type.toString(), 
                           category);
    }
    
    /**
     * Override equals method for comparison
     * @param obj Object to compare
     * @return boolean indicating equality
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        BudgetEntry that = (BudgetEntry) obj;
        return Double.compare(that.amount, amount) == 0 &&
               date.equals(that.date) &&
               description.equals(that.description) &&
               type == that.type &&
               category.equals(that.category);
    }
    
    /**
     * Override hashCode method
     * @return int hash code
     */
    @Override
    public int hashCode() {
        int result = date.hashCode();
        result = 31 * result + description.hashCode();
        result = 31 * result + Double.hashCode(amount);
        result = 31 * result + type.hashCode();
        result = 31 * result + category.hashCode();
        return result;
    }
}
