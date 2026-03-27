# Data Flow Diagrams (DFDs) and Flowcharts

## Data Flow Diagrams (DFDs)

### Level 0 DFD - Context Diagram

```
                    ┌─────────────────┐
                    │                 │
                    │   Budget Data   │
                    │     Files       │
                    │                 │
                    └─────────┬───────┘
                              │
                              │
                    ┌─────────▼───────┐
                    │                 │
                    │ Budget Tracker  │
                    │   Application   │
                    │                 │
                    └─────────┬───────┘
                              │
                              │
                    ┌─────────▼───────┐
                    │                 │
                    │     User        │
                    │                 │
                    └─────────────────┘
```

### Level 1 DFD - Main Processes

```
┌─────────────┐    Budget Entry Data    ┌─────────────────┐
│             │ ──────────────────────► │                 │
│    User     │                         │  1.0 Process    │
│             │ ◄────────────────────── │   Budget        │
│             │    Validation Messages  │   Entries       │
└─────────────┘                         └─────────┬───────┘
                                                  │
                                                  │ Validated Data
                                                  ▼
┌─────────────┐    Budget Data         ┌─────────────────┐
│             │ ◄───────────────────── │                 │
│ 2.0 Manage  │                         │ 3.0 Calculate   │
│   Data      │ ──────────────────────► │   Totals        │
│             │    Updated Data        │                 │
└─────────────┘                         └─────────┬───────┘
        │                                        │
        │ File Operations                        │ Summary Data
        ▼                                        ▼
┌─────────────┐                         ┌─────────────────┐
│             │                         │                 │
│ 4.0 File    │                         │ 5.0 Display     │
│ Operations  │                         │   Results       │
│             │                         │                 │
└─────────────┘                         └─────────────────┘
```

### Level 2 DFD - Detailed Process Flows

#### Process 1.0 - Process Budget Entries

```
┌─────────────┐    Entry Data    ┌─────────────────┐
│             │ ───────────────► │                 │
│    User     │                  │ 1.1 Validate    │
│             │ ◄─────────────── │   Input         │
└─────────────┘   Error Messages └─────────┬───────┘
                                           │
                                           │ Valid Data
                                           ▼
┌─────────────┐    Budget Entry  ┌─────────────────┐
│             │ ◄─────────────── │                 │
│ 1.2 Create  │                  │ 1.3 Store       │
│   Entry     │ ───────────────► │   Entry         │
│             │    Entry Object  │                 │
└─────────────┘                  └─────────────────┘
```

#### Process 2.0 - Manage Data

```
┌─────────────┐    CRUD Request  ┌─────────────────┐
│             │ ───────────────► │                 │
│    User     │                  │ 2.1 Process     │
│             │ ◄─────────────── │   Request       │
└─────────────┘   Response       └─────────┬───────┘
                                           │
                                           │ Operation
                                           ▼
┌─────────────┐    Updated Data  ┌─────────────────┐
│             │ ◄─────────────── │                 │
│ 2.2 Update  │                  │ 2.3 Refresh     │
│   Storage   │ ───────────────► │   Display       │
│             │    Data          │                 │
└─────────────┘                  └─────────────────┘
```

## Flowcharts

### Main Application Flow

```
                    START
                      │
                      ▼
              ┌───────────────┐
              │ Initialize    │
              │ Application   │
              └───────┬───────┘
                      │
                      ▼
              ┌───────────────┐
              │ Display Main  │
              │ Window        │
              └───────┬───────┘
                      │
                      ▼
              ┌───────────────┐
              │ Wait for User │
              │ Action        │
              └───────┬───────┘
                      │
                      ▼
              ┌───────────────┐
              │ User Action?  │
              └───────┬───────┘
                      │
            ┌─────────┼─────────┐
            │         │         │
            ▼         ▼         ▼
    ┌───────────┐ ┌───────────┐ ┌───────────┐
    │ Add Entry │ │ Edit      │ │ Delete    │
    │           │ │ Entry     │ │ Entry     │
    └─────┬─────┘ └─────┬─────┘ └─────┬─────┘
          │             │             │
          └─────────────┼─────────────┘
                        │
                        ▼
              ┌───────────────┐
              │ Update        │
              │ Display       │
              └───────┬───────┘
                      │
                      ▼
              ┌───────────────┐
              │ Continue?     │
              └───────┬───────┘
                      │
                      ▼
                    END
```

### Add Entry Process Flow

```
                    START
                      │
                      ▼
              ┌───────────────┐
              │ Get User      │
              │ Input         │
              └───────┬───────┘
                      │
                      ▼
              ┌───────────────┐
              │ Validate      │
              │ Input Data    │
              └───────┬───────┘
                      │
                      ▼
              ┌───────────────┐
              │ Valid?        │
              └───────┬───────┘
                      │
                 ┌────┴────┐
                 │         │
                 ▼         ▼
        ┌─────────────┐ ┌─────────────┐
        │ Show Error  │ │ Create      │
        │ Message     │ │ Entry       │
        └─────┬───────┘ └─────┬───────┘
              │               │
              └───────┬───────┘
                      │
                      ▼
              ┌───────────────┐
              │ Add to        │
              │ Collection    │
              └───────┬───────┘
                      │
                      ▼
              ┌───────────────┐
              │ Update        │
              │ Display       │
              └───────┬───────┘
                      │
                      ▼
                    END
```

### File Operations Flow

```
                    START
                      │
                      ▼
              ┌───────────────┐
              │ User Selects  │
              │ File Operation│
              └───────┬───────┘
                      │
                      ▼
              ┌───────────────┐
              │ Operation?    │
              └───────┬───────┘
                      │
            ┌─────────┼─────────┐
            │         │         │
            ▼         ▼         ▼
    ┌───────────┐ ┌───────────┐ ┌───────────┐
    │ Save      │ │ Load      │ │ Clear     │
    │ Data      │ │ Data      │ │ Data      │
    └─────┬─────┘ └─────┬─────┘ └─────┬─────┘
          │             │             │
          ▼             ▼             ▼
    ┌───────────┐ ┌───────────┐ ┌───────────┐
    │ Open File │ │ Open File │ │ Confirm   │
    │ Dialog    │ │ Dialog    │ │ Action    │
    └─────┬─────┘ └─────┬─────┘ └─────┬─────┘
          │             │             │
          ▼             ▼             ▼
    ┌───────────┐ ┌───────────┐ ┌───────────┐
    │ Write     │ │ Read      │ │ Clear     │
    │ Data      │ │ Data      │ │ Collection│
    └─────┬─────┘ └─────┬─────┘ └─────┬─────┘
          │             │             │
          └─────────────┼─────────────┘
                        │
                        ▼
              ┌───────────────┐
              │ Update        │
              │ Display       │
              └───────┬───────┘
                      │
                      ▼
                    END
```

### Data Validation Flow

```
                    START
                      │
                      ▼
              ┌───────────────┐
              │ Get Input     │
              │ Data          │
              └───────┬───────┘
                      │
                      ▼
              ┌───────────────┐
              │ Check Date    │
              │ Format        │
              └───────┬───────┘
                      │
                      ▼
              ┌───────────────┐
              │ Valid Date?   │
              └───────┬───────┘
                      │
                 ┌────┴────┐
                 │         │
                 ▼         ▼
        ┌─────────────┐ ┌─────────────┐
        │ Return      │ │ Check       │
        │ Error       │ │ Description │
        └─────────────┘ └─────┬───────┘
                              │
                              ▼
                    ┌───────────────┐
                    │ Description   │
                    │ Empty?        │
                    └───────┬───────┘
                            │
                       ┌────┴────┐
                       │         │
                       ▼         ▼
              ┌─────────────┐ ┌─────────────┐
              │ Return      │ │ Check       │
              │ Error       │ │ Amount      │
              └─────────────┘ └─────┬───────┘
                                    │
                                    ▼
                          ┌───────────────┐
                          │ Valid         │
                          │ Amount?       │
                          └───────┬───────┘
                                  │
                             ┌────┴────┐
                             │         │
                             ▼         ▼
                    ┌─────────────┐ ┌─────────────┐
                    │ Return      │ │ Return      │
                    │ Error       │ │ Success     │
                    └─────────────┘ └─────────────┘
```

## Process Diagrams

### System Process Overview

```
┌─────────────────────────────────────────────────────────────┐
│                    Budget Tracker System                    │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  ┌─────────────┐    ┌─────────────┐    ┌─────────────┐     │
│  │   Input     │    │  Processing │    │   Output    │     │
│  │   Layer     │    │    Layer    │    │   Layer     │     │
│  │             │    │             │    │             │     │
│  │ • Date      │───►│ • Validate  │───►│ • Table     │     │
│  │ • Desc      │    │ • Calculate │    │ • Summary   │     │
│  │ • Amount    │    │ • Store     │    │ • Reports   │     │
│  │ • Type      │    │ • Filter    │    │ • Files     │     │
│  │ • Category  │    │ • Sort      │    │             │     │
│  └─────────────┘    └─────────────┘    └─────────────┘     │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

### Data Processing Pipeline

```
Input Data ──► Validation ──► Processing ──► Storage ──► Display
    │              │             │            │           │
    ▼              ▼             ▼            ▼           ▼
┌─────────┐  ┌─────────┐  ┌─────────┐  ┌─────────┐  ┌─────────┐
│ User    │  │ Check   │  │ Create  │  │ Save to │  │ Update  │
│ Entry   │  │ Format  │  │ Object  │  │ File    │  │ GUI     │
│         │  │ Validate│  │ Process │  │ Memory  │  │ Table   │
└─────────┘  └─────────┘  └─────────┘  └─────────┘  └─────────┘
```

### File Operations Process

```
┌─────────────────────────────────────────────────────────────┐
│                    File Operations Process                   │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  Save Process:                    Load Process:             │
│  ┌─────────────┐                 ┌─────────────┐            │
│  │ Get Data    │                 │ Select File │            │
│  │ Collection  │                 │             │            │
│  └─────┬───────┘                 └─────┬───────┘            │
│        │                               │                    │
│        ▼                               ▼                    │
│  ┌─────────────┐                 ┌─────────────┐            │
│  │ Convert to  │                 │ Read File   │            │
│  │ String      │                 │ Content     │            │
│  │ Format      │                 │             │            │
│  └─────┬───────┘                 └─────┬───────┘            │
│        │                               │                    │
│        ▼                               ▼                    │
│  ┌─────────────┐                 ┌─────────────┐            │
│  │ Write to    │                 │ Parse Data  │            │
│  │ File        │                 │             │            │
│  └─────┬───────┘                 └─────┬───────┘            │
│        │                               │                    │
│        ▼                               ▼                    │
│  ┌─────────────┐                 ┌─────────────┐            │
│  │ Confirm     │                 │ Update      │            │
│  │ Success     │                 │ Collection  │            │
│  └─────────────┘                 └─────────────┘            │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

### Error Handling Process

```
┌─────────────────────────────────────────────────────────────┐
│                    Error Handling Process                    │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  ┌─────────────┐    ┌─────────────┐    ┌─────────────┐     │
│  │ Detect      │    │ Categorize  │    │ Handle      │     │
│  │ Error       │    │ Error       │    │ Error       │     │
│  │             │    │             │    │             │     │
│  └─────┬───────┘    └─────┬───────┘    └─────┬───────┘     │
│        │                  │                  │             │
│        ▼                  ▼                  ▼             │
│  ┌─────────────┐    ┌─────────────┐    ┌─────────────┐     │
│  │ Input       │    │ Validation  │    │ Show User   │     │
│  │ Error       │    │ Error       │    │ Message     │     │
│  │             │    │             │    │             │     │
│  └─────────────┘    └─────────────┘    └─────────────┘     │
│        │                  │                  │             │
│        ▼                  ▼                  ▼             │
│  ┌─────────────┐    ┌─────────────┐    ┌─────────────┐     │
│  │ File I/O    │    │ System      │    │ Log Error   │     │
│  │ Error       │    │ Error       │    │ Continue    │     │
│  │             │    │             │    │ Operation   │     │
│  └─────────────┘    └─────────────┘    └─────────────┘     │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

## Summary

These diagrams provide a comprehensive view of the Budget Tracker Application's data flow, processing logic, and system architecture. They serve as essential documentation for understanding the application's design and can be used for:

1. **Development Reference**: Understanding system behavior during development
2. **Testing Guidance**: Identifying test scenarios and data paths
3. **Maintenance Support**: Troubleshooting and system modifications
4. **User Training**: Explaining system operation to end users
5. **Documentation**: Complete technical documentation for the project
