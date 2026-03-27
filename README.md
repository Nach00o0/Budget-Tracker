# Budget Tracker Application

## Project Overview

The Budget Tracker Application is a comprehensive Java-based desktop application designed to help households manage their financial budget by tracking income, expenses, and recurring costs. The application provides a user-friendly graphical interface for adding, editing, and managing budget entries with date-based filtering and file persistence capabilities.

## Table of Contents

1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Customer Requirements](#customer-requirements)
4. [System Architecture](#system-architecture)
5. [Features](#features)
6. [Installation and Setup](#installation-and-setup)
7. [Usage Guide](#usage-guide)
8. [File Format](#file-format)
9. [Technical Specifications](#technical-specifications)
10. [Testing](#testing)
11. [Future Enhancements](#future-enhancements)

## Introduction

In today's fast-paced world, managing household finances has become increasingly complex. The Budget Tracker Application addresses this need by providing a simple yet powerful tool for tracking and managing household budgets. The application allows users to record income, expenses, and recurring costs with associated dates, providing a comprehensive view of their financial situation.

## Problem Statement

The application solves the following key problems:

- **Lack of organized budget tracking**: Many households struggle to keep track of their income and expenses in an organized manner.
- **Difficulty in analyzing spending patterns**: Without proper categorization and date tracking, it's challenging to identify spending trends.
- **Data persistence**: The need to save budget data for future reference and analysis.
- **Date-based analysis**: The ability to view budget information for specific time periods.
- **Data editing capabilities**: The need to modify existing budget entries as circumstances change.

## Customer Requirements

### Functional Requirements

1. **Budget Entry Management**
   - Add new budget entries (income, expenses, recurring costs)
   - Edit existing budget entries
   - Delete budget entries
   - View all budget entries in a tabular format

2. **Data Persistence**
   - Save budget data to file
   - Load budget data from file
   - Support for multiple data files

3. **Date Range Filtering**
   - Filter entries by date range
   - Display totals for specific time periods
   - Show net budget calculations

4. **Summary and Reporting**
   - Display total income, expenses, and recurring costs
   - Calculate net budget (Income - Expenses - Recurring Costs)
   - Real-time updates of summary information

5. **Data Validation**
   - Input validation for all fields
   - Date format validation
   - Amount validation (non-negative values)

### Non-Functional Requirements

1. **User Interface**
   - Intuitive graphical user interface
   - Easy-to-use forms and controls
   - Clear data presentation

2. **Performance**
   - Fast data loading and saving
   - Responsive user interface
   - Efficient memory usage

3. **Reliability**
   - Error handling for file operations
   - Data integrity validation
   - Graceful error recovery

## System Architecture

The application follows a layered architecture pattern:

```
┌─────────────────────────────────────┐
│           Presentation Layer        │
│         (BudgetTrackerGUI)          │
├─────────────────────────────────────┤
│           Business Logic Layer      │
│          (BudgetManager)            │
├─────────────────────────────────────┤
│            Data Model Layer         │
│          (BudgetEntry)              │
├─────────────────────────────────────┤
│           Persistence Layer         │
│         (File I/O Operations)       │
└─────────────────────────────────────┘
```

### Component Description

1. **BudgetEntry**: Represents a single budget entry with date, description, amount, type, and category.
2. **BudgetManager**: Manages all budget entries, provides CRUD operations, and handles file persistence.
3. **BudgetTrackerGUI**: Provides the graphical user interface for user interaction.

## Features

### Core Features

1. **Add Budget Entry**
   - Date selection (defaults to current date)
   - Description input
   - Amount input with validation
   - Type selection (Income, Expense, Recurring Cost)
   - Category selection (predefined categories)

2. **Edit Budget Entry**
   - Double-click on table row to edit
   - Pre-populated form with existing data
   - Update and save changes

3. **Delete Budget Entry**
   - Select entry and confirm deletion
   - Immediate removal from data

4. **Date Range Filtering**
   - Specify start and end dates
   - Filter entries within date range
   - Update summary for filtered period

5. **File Operations**
   - Save data to custom file location
   - Load data from existing files
   - Default file format support

6. **Summary Display**
   - Total Income
   - Total Expenses
   - Total Recurring Costs
   - Net Budget calculation

### Advanced Features

1. **Data Validation**
   - Date format validation (yyyy-MM-dd)
   - Amount validation (non-negative)
   - Required field validation

2. **User Experience**
   - Intuitive interface design
   - Clear error messages
   - Confirmation dialogs for destructive actions

3. **Data Management**
   - Clear all entries option
   - Show all entries (reset filters)
   - Real-time summary updates

## Installation and Setup

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Java Runtime Environment (JRE) 8 or higher
- Windows 2000 or higher (or compatible operating system)
- Minimum 256 MB RAM
- Pentium 166 or better processor

### Installation Steps

1. **Download the Application**
   - Download all Java source files:
     - `BudgetEntry.java`
     - `BudgetManager.java`
     - `BudgetTrackerGUI.java`

2. **Compile the Application**
   ```bash
   javac *.java
   ```

3. **Run the Application**
   ```bash
   java BudgetTrackerGUI
   ```

### Alternative Setup with IDE

1. **Using Eclipse/IntelliJ IDEA**
   - Create a new Java project
   - Add the source files to the project
   - Build and run the project

2. **Using Visual Studio Code**
   - Install Java Extension Pack
   - Open the project folder
   - Run the application using the integrated terminal

## Usage Guide

### Getting Started

1. **Launch the Application**
   - Run the `BudgetTrackerGUI` class
   - The main window will appear with input fields and an empty table

2. **Adding Your First Entry**
   - Enter the date (or use the default current date)
   - Type a description for the entry
   - Enter the amount
   - Select the type (Income, Expense, or Recurring Cost)
   - Choose a category
   - Click "Add Entry"

3. **Viewing Entries**
   - All entries appear in the table below the input form
   - Entries are displayed with date, description, amount, type, and category

### Managing Entries

1. **Editing an Entry**
   - Double-click on any row in the table
   - Modify the fields as needed
   - Click OK to save changes

2. **Deleting an Entry**
   - Select a row in the table
   - Click "Delete Entry"
   - Confirm the deletion

3. **Filtering by Date Range**
   - Enter start and end dates in the filter panel
   - Click "Filter by Date"
   - View only entries within the specified range

### File Operations

1. **Saving Data**
   - Click "Save to File"
   - Choose a location and filename
   - Data will be saved in text format

2. **Loading Data**
   - Click "Load from File"
   - Select an existing budget data file
   - All entries will be loaded and displayed

### Understanding the Summary

The summary panel shows:
- **Total Income**: Sum of all income entries
- **Total Expenses**: Sum of all expense entries
- **Total Recurring**: Sum of all recurring cost entries
- **Net Budget**: Income - Expenses - Recurring Costs

## File Format

The application uses a simple text-based format for data persistence:

```
Date|Description|Amount|Type|Category
2024-01-15|Salary|5000.00|INCOME|General
2024-01-16|Groceries|150.00|EXPENSE|Food
2024-01-17|Rent|1200.00|RECURRING|Utilities
```

### File Format Specification

- **Delimiter**: Pipe character (|)
- **Date Format**: yyyy-MM-dd
- **Amount Format**: Decimal number with two decimal places
- **Type**: INCOME, EXPENSE, or RECURRING
- **Category**: User-defined category name

## Technical Specifications

### Programming Language
- **Java**: Object-oriented programming language
- **Version**: Java 8 or higher

### GUI Framework
- **Swing**: Java's built-in GUI toolkit
- **Components**: JFrame, JTable, JPanel, JButton, JTextField, JComboBox

### Data Structures
- **ArrayList**: For storing budget entries
- **HashMap**: For summary calculations
- **Stream API**: For data filtering and processing

### Design Patterns
- **Model-View-Controller (MVC)**: Separation of concerns
- **Data Transfer Object (DTO)**: BudgetEntry class
- **Repository Pattern**: BudgetManager class

### Error Handling
- **Input Validation**: Comprehensive validation for all user inputs
- **Exception Handling**: Try-catch blocks for file operations
- **User Feedback**: Clear error messages and confirmations

## Testing

### Unit Testing Checklist

- [ ] BudgetEntry creation and validation
- [ ] BudgetManager CRUD operations
- [ ] File save/load operations
- [ ] Date range filtering
- [ ] Summary calculations
- [ ] Input validation
- [ ] Error handling

### Integration Testing

- [ ] GUI component integration
- [ ] Data flow between components
- [ ] File I/O integration
- [ ] User workflow testing

### User Acceptance Testing

- [ ] Add entry functionality
- [ ] Edit entry functionality
- [ ] Delete entry functionality
- [ ] Date range filtering
- [ ] File operations
- [ ] Summary display accuracy

## Future Enhancements

### Planned Features

1. **Advanced Reporting**
   - Monthly/yearly reports
   - Category-wise analysis
   - Spending trend charts

2. **Data Export**
   - CSV export functionality
   - PDF report generation
   - Excel integration

3. **Enhanced Categories**
   - Custom category creation
   - Category management
   - Category-based filtering

4. **Backup and Recovery**
   - Automatic backup
   - Data recovery options
   - Version history

5. **Multi-user Support**
   - User authentication
   - Multiple user profiles
   - Data sharing capabilities

### Technical Improvements

1. **Database Integration**
   - SQLite database support
   - Advanced querying capabilities
   - Data relationships

2. **Performance Optimization**
   - Lazy loading for large datasets
   - Caching mechanisms
   - Memory optimization

3. **Enhanced UI/UX**
   - Modern look and feel
   - Responsive design
   - Accessibility improvements

## Conclusion

The Budget Tracker Application provides a comprehensive solution for household budget management. With its intuitive interface, robust data management capabilities, and flexible file operations, it serves as an effective tool for tracking and analyzing household finances. The application's modular design allows for future enhancements and scalability.

The project successfully addresses all the requirements specified in the problem statement while providing additional features that enhance the user experience. The comprehensive documentation ensures easy maintenance and future development.

---

**Project Information:**
- **Version**: 1.0
- **Last Updated**: 2024
- **Author**: Budget Tracker Application Team
- **License**: Educational Use
