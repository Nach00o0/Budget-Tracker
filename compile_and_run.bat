@echo off
echo Budget Tracker Application - Compilation and Execution Script
echo ============================================================
echo.

echo Checking Java installation...
java -version
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 8 or higher and try again
    pause
    exit /b 1
)

echo.
echo Compiling Java source files...
javac *.java
if %errorlevel% neq 0 (
    echo ERROR: Compilation failed
    echo Please check for syntax errors in the source files
    pause
    exit /b 1
)

echo.
echo Compilation successful!
echo.
echo Starting Budget Tracker Application...
echo.

java BudgetTrackerGUI

echo.
echo Application closed.
pause
