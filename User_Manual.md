# Budget Tracker Application - User Manual

## Table of Contents

1. [Introduction](#introduction)
2. [Getting Started](#getting-started)
3. [Main Interface Overview](#main-interface-overview)
4. [Adding Budget Entries](#adding-budget-entries)
5. [Managing Entries](#managing-entries)
6. [Filtering and Viewing Data](#filtering-and-viewing-data)
7. [File Operations](#file-operations)
8. [Understanding the Summary](#understanding-the-summary)
9. [Troubleshooting](#troubleshooting)
10. [Frequently Asked Questions](#frequently-asked-questions)

---

## Introduction

Welcome to the Budget Tracker Application! This user manual will guide you through all the features and functions of the application, helping you effectively manage your household budget.

The Budget Tracker Application is designed to help you:
- Track your income, expenses, and recurring costs
- Organize your budget entries by date and category
- Save and load your budget data
- View summaries and analyze your spending patterns
- Filter data by date ranges for better analysis

---

## Getting Started

### System Requirements

Before using the application, ensure your system meets these requirements:
- **Operating System**: Windows 2000 or higher (or compatible OS)
- **Java Runtime**: Java 8 or higher
- **Memory**: Minimum 256 MB RAM
- **Processor**: Pentium 166 or better

### Installation

1. **Download the Application Files**
   - Ensure you have all three Java files:
     - `BudgetEntry.java`
     - `BudgetManager.java`
     - `BudgetTrackerGUI.java`

2. **Compile the Application**
   - Open Command Prompt or Terminal
   - Navigate to the folder containing the Java files
   - Run: `javac *.java`

3. **Launch the Application**
   - Run: `java BudgetTrackerGUI`
   - The main window will appear

### First Launch

When you first launch the application, you'll see:
- An empty table for budget entries
- Input fields for adding new entries
- Summary panel showing zeros
- Action buttons on the right side

---

## Main Interface Overview

The application window is divided into several main sections:

### 1. Add/Edit Budget Entry Panel (Top)
This section contains form fields for entering new budget entries:
- **Date Field**: Enter the date for your entry
- **Description Field**: Describe what the entry is for
- **Amount Field**: Enter the monetary amount
- **Type Dropdown**: Choose between Income, Expense, or Recurring Cost
- **Category Dropdown**: Select a category for organization

### 2. Budget Entries Table (Center)
This table displays all your budget entries with columns for:
- Date
- Description
- Amount
- Type
- Category

### 3. Date Range Filter Panel (Right Side)
Use this section to filter entries by date range:
- **Start Date**: Beginning of the date range
- **End Date**: End of the date range

### 4. Action Buttons (Right Side)
- **Add Entry**: Add a new budget entry
- **Edit Entry**: Modify an existing entry
- **Delete Entry**: Remove an entry
- **Filter by Date**: Show only entries within date range
- **Show All**: Display all entries
- **Save to File**: Save your data
- **Load from File**: Load previously saved data
- **Clear All**: Remove all entries

### 5. Budget Summary Panel (Bottom)
Shows totals for:
- Total Income
- Total Expenses
- Total Recurring Costs
- Net Budget (Income - Expenses - Recurring Costs)

---

## Adding Budget Entries

### Step-by-Step Guide

1. **Enter the Date**
   - Click in the Date field
   - Type the date in format: YYYY-MM-DD (e.g., 2024-01-15)
   - Or leave the default current date

2. **Enter Description**
   - Click in the Description field
   - Type a clear description (e.g., "Salary", "Groceries", "Rent")

3. **Enter Amount**
   - Click in the Amount field
   - Type the amount as a number (e.g., 5000.00)
   - Do not include currency symbols

4. **Select Type**
   - Click the Type dropdown
   - Choose from:
     - **Income**: Money coming in (salary, bonuses, etc.)
     - **Expense**: One-time expenses (groceries, gas, etc.)
     - **Recurring Cost**: Regular payments (rent, utilities, etc.)

5. **Select Category**
   - Click the Category dropdown
   - Choose from predefined categories:
     - General
     - Food
     - Transportation
     - Entertainment
     - Utilities
     - Healthcare
     - Education
     - Shopping
     - Other

6. **Add the Entry**
   - Click the "Add Entry" button
   - The entry will appear in the table
   - The summary will update automatically

### Tips for Adding Entries

- **Be Specific**: Use clear, descriptive names for your entries
- **Use Categories**: Categorize entries to better organize your budget
- **Regular Updates**: Add entries regularly to maintain accurate records
- **Double-Check Amounts**: Verify amounts before adding entries

---

## Managing Entries

### Editing Entries

1. **Select the Entry**
   - Click on any row in the table to select it
   - Or double-click on a row to start editing immediately

2. **Start Editing**
   - Click the "Edit Entry" button
   - Or double-click on the table row

3. **Modify Fields**
   - The input fields will be populated with current values
   - Change any field as needed
   - All validation rules apply

4. **Save Changes**
   - Click "OK" in the confirmation dialog
   - The entry will be updated in the table
   - The summary will refresh automatically

### Deleting Entries

1. **Select the Entry**
   - Click on the row you want to delete

2. **Confirm Deletion**
   - Click the "Delete Entry" button
   - A confirmation dialog will appear
   - Click "Yes" to confirm deletion

3. **Entry Removed**
   - The entry will be removed from the table
   - The summary will update automatically

### Important Notes

- **Double-Click Editing**: You can double-click any table row to edit it directly
- **Confirmation Required**: Deletion requires confirmation to prevent accidents
- **Immediate Updates**: All changes are reflected immediately in the summary

---

## Filtering and Viewing Data

### Date Range Filtering

1. **Set Date Range**
   - Enter start date in the "Start Date" field
   - Enter end date in the "End Date" field
   - Use format: YYYY-MM-DD

2. **Apply Filter**
   - Click "Filter by Date" button
   - Only entries within the date range will be displayed
   - The summary will show totals for the filtered period only

3. **Clear Filter**
   - Click "Show All" button
   - All entries will be displayed again
   - The summary will show totals for all entries

### Viewing Options

- **Sort by Date**: Entries are displayed in chronological order
- **Table Scrolling**: Use scroll bars to view large numbers of entries
- **Column Resizing**: Drag column borders to resize columns

### Filtering Tips

- **Monthly Views**: Use first and last day of month for monthly summaries
- **Yearly Views**: Use January 1st and December 31st for yearly summaries
- **Custom Periods**: Set any date range for custom analysis periods

---

## File Operations

### Saving Your Data

1. **Click "Save to File"**
   - A file dialog will open
   - Navigate to your desired folder
   - Enter a filename (e.g., "MyBudget2024.txt")
   - Click "Save"

2. **Confirmation**
   - A success message will appear
   - Your data is now saved

### Loading Your Data

1. **Click "Load from File"**
   - A file dialog will open
   - Navigate to your saved budget file
   - Select the file
   - Click "Open"

2. **Data Loaded**
   - All entries from the file will be loaded
   - The table and summary will update
   - A success message will appear

### File Format

Your budget data is saved in a simple text format:
```
2024-01-15|Salary|5000.00|INCOME|General
2024-01-16|Groceries|150.00|EXPENSE|Food
2024-01-17|Rent|1200.00|RECURRING|Utilities
```

### File Management Tips

- **Regular Backups**: Save your data regularly to prevent loss
- **Descriptive Names**: Use clear filenames (e.g., "Budget_2024_January.txt")
- **Multiple Files**: You can maintain separate files for different time periods
- **File Location**: Choose a location you can easily remember

---

## Understanding the Summary

The Budget Summary panel provides key financial insights:

### Summary Components

1. **Total Income**
   - Sum of all entries marked as "Income"
   - Shows money coming into your household

2. **Total Expenses**
   - Sum of all entries marked as "Expense"
   - Shows one-time spending

3. **Total Recurring**
   - Sum of all entries marked as "Recurring Cost"
   - Shows regular, ongoing payments

4. **Net Budget**
   - Calculated as: Income - Expenses - Recurring Costs
   - Positive values indicate surplus
   - Negative values indicate deficit

### Interpreting the Summary

- **Positive Net Budget**: You're spending less than you earn
- **Negative Net Budget**: You're spending more than you earn
- **Balanced Budget**: Income equals expenses plus recurring costs

### Summary Updates

- **Real-Time**: Summary updates immediately when you add, edit, or delete entries
- **Filtered Views**: When using date filters, summary shows totals for that period only
- **Accurate Calculations**: All calculations are performed automatically

---

## Troubleshooting

### Common Issues and Solutions

#### Application Won't Start
**Problem**: Error when trying to run the application
**Solutions**:
- Ensure Java is installed: Run `java -version` in command prompt
- Check that all .java files are in the same folder
- Verify compilation was successful: Run `javac *.java` again

#### Date Format Errors
**Problem**: "Invalid Date" error message
**Solutions**:
- Use format: YYYY-MM-DD (e.g., 2024-01-15)
- Ensure month is 01-12 and day is 01-31
- Check for typos in the date

#### Amount Validation Errors
**Problem**: "Invalid Amount" error message
**Solutions**:
- Enter only numbers (e.g., 150.00)
- Do not include currency symbols ($, €, £)
- Ensure amount is not negative
- Use decimal point, not comma

#### File Save/Load Issues
**Problem**: Cannot save or load files
**Solutions**:
- Check file permissions in the target folder
- Ensure sufficient disk space
- Try saving to a different location
- Verify file is not open in another program

#### Table Not Updating
**Problem**: Changes not reflected in the table
**Solutions**:
- Click "Show All" to refresh the display
- Check if date filters are applied
- Restart the application if necessary

### Error Messages

| Error Message | Cause | Solution |
|---------------|-------|----------|
| "Please enter a valid date" | Incorrect date format | Use YYYY-MM-DD format |
| "Please enter a description" | Empty description field | Enter a description |
| "Please enter a valid amount" | Invalid amount format | Enter numbers only |
| "Amount cannot be negative" | Negative amount entered | Enter positive amount |
| "Start date cannot be after end date" | Invalid date range | Correct the date range |
| "Please select an entry" | No entry selected | Click on a table row |

---

## Frequently Asked Questions

### General Questions

**Q: Can I use this application on different computers?**
A: Yes, as long as the computer has Java installed. You can save your data to a file and load it on any computer.

**Q: How many entries can I store?**
A: The application can handle thousands of entries efficiently. There's no hard limit, but very large datasets may slow down the interface.

**Q: Can I change the categories?**
A: The current version uses predefined categories. Future versions may allow custom categories.

**Q: Is my data secure?**
A: Your data is stored locally on your computer in text files. The application doesn't send data over the internet.

### Data Management

**Q: Can I export my data to Excel?**
A: The current version saves data in text format. You can open the saved files in Excel and use the "Text to Columns" feature to separate the data.

**Q: What happens if I accidentally delete an entry?**
A: Deleted entries cannot be recovered unless you have a backup file. Always save your data regularly.

**Q: Can I have multiple budget files?**
A: Yes, you can create and maintain multiple budget files for different purposes (e.g., personal, business, different years).

**Q: How do I backup my data?**
A: Simply save your data to a file and store it in a safe location. Consider creating multiple backup copies.

### Technical Questions

**Q: What Java version do I need?**
A: Java 8 or higher is recommended. The application uses standard Java features available in most versions.

**Q: Can I run this on Mac or Linux?**
A: Yes, as long as Java is installed. The application is platform-independent.

**Q: Why is the application slow with many entries?**
A: Large numbers of entries (10,000+) may slow down the interface. Consider using date filters to view smaller subsets.

**Q: Can I modify the source code?**
A: Yes, the source code is provided. You can modify it to add features or customize the interface.

### Usage Questions

**Q: What's the difference between Expense and Recurring Cost?**
A: Expenses are one-time purchases (groceries, gas), while Recurring Costs are regular payments (rent, utilities, subscriptions).

**Q: How often should I update my budget?**
A: Update your budget regularly, ideally daily or weekly, to maintain accurate records.

**Q: Can I track multiple bank accounts?**
A: The current version doesn't separate by account, but you can use categories or descriptions to indicate the source.

**Q: What if I make a mistake in an entry?**
A: You can edit any entry by double-clicking on it or selecting it and clicking "Edit Entry".

---

## Support and Contact

If you encounter issues not covered in this manual:

1. **Check the Troubleshooting section** above
2. **Review the error messages** and suggested solutions
3. **Ensure your system meets** the minimum requirements
4. **Try restarting** the application
5. **Check your Java installation** if problems persist

### Getting Help

- **Documentation**: Refer to the Project Report for technical details
- **Code Comments**: The source code includes detailed comments
- **Error Messages**: The application provides clear error messages and suggestions

---

## Conclusion

The Budget Tracker Application is designed to be intuitive and easy to use. With regular use, you'll develop a comprehensive understanding of your household finances and be able to make informed financial decisions.

Remember to:
- **Save your data regularly**
- **Use clear, descriptive entries**
- **Categorize your expenses**
- **Review your summary regularly**
- **Backup your data files**

Thank you for using the Budget Tracker Application!

---

**Version**: 1.0  
**Last Updated**: 2024  
**Application**: Budget Tracker  
**Platform**: Java Desktop Application
