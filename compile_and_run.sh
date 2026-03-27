#!/bin/bash

echo "Budget Tracker Application - Compilation and Execution Script"
echo "============================================================"
echo

echo "Checking Java installation..."
java -version
if [ $? -ne 0 ]; then
    echo "ERROR: Java is not installed or not in PATH"
    echo "Please install Java 8 or higher and try again"
    exit 1
fi

echo
echo "Compiling Java source files..."
javac *.java
if [ $? -ne 0 ]; then
    echo "ERROR: Compilation failed"
    echo "Please check for syntax errors in the source files"
    exit 1
fi

echo
echo "Compilation successful!"
echo
echo "Starting Budget Tracker Application..."
echo

java BudgetTrackerGUI

echo
echo "Application closed."
