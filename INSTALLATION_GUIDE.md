# Budget Tracker Application - Installation Guide

## Prerequisites

Before installing and running the Budget Tracker Application, ensure your system meets the following requirements:

### System Requirements
- **Operating System**: Windows 2000 or higher, macOS, or Linux
- **Processor**: Pentium 166 or better
- **Memory**: Minimum 256 MB RAM (512 MB recommended)
- **Storage**: 50 MB free disk space
- **Java Runtime Environment**: Java 8 or higher

## Java Installation

### For Windows Users

#### Method 1: Download from Oracle
1. Visit [Oracle Java Downloads](https://www.oracle.com/java/technologies/downloads/)
2. Download Java 8 or higher (JDK recommended)
3. Run the installer and follow the installation wizard
4. Ensure Java is added to your system PATH

#### Method 2: Using Package Manager (if available)
```cmd
# Using Chocolatey
choco install openjdk

# Using Scoop
scoop install openjdk
```

#### Method 3: Manual Installation
1. Download OpenJDK from [Adoptium](https://adoptium.net/)
2. Extract to a folder (e.g., `C:\Program Files\Java\jdk-11`)
3. Add the `bin` folder to your system PATH
4. Set JAVA_HOME environment variable

### For macOS Users

#### Method 1: Using Homebrew
```bash
# Install Homebrew if not already installed
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# Install Java
brew install openjdk
```

#### Method 2: Download from Oracle
1. Visit [Oracle Java Downloads](https://www.oracle.com/java/technologies/downloads/)
2. Download the macOS installer
3. Run the installer package

### For Linux Users

#### Ubuntu/Debian
```bash
# Update package list
sudo apt update

# Install OpenJDK
sudo apt install openjdk-11-jdk

# Verify installation
java -version
javac -version
```

#### CentOS/RHEL/Fedora
```bash
# Install OpenJDK
sudo yum install java-11-openjdk-devel

# Or for newer versions
sudo dnf install java-11-openjdk-devel

# Verify installation
java -version
javac -version
```

## Verifying Java Installation

After installing Java, verify the installation by opening a command prompt/terminal and running:

```bash
java -version
javac -version
```

You should see output similar to:
```
java version "11.0.12" 2021-07-20 LTS
Java(TM) SE Runtime Environment 18.9 (build 11.0.12+8-LTS-237)
Java HotSpot(TM) 64-Bit Server VM 18.9 (build 11.0.12+8-LTS-237, mixed mode)
```

## Application Installation

### Step 1: Download Application Files

Ensure you have all the following files in a single folder:
- `BudgetEntry.java`
- `BudgetManager.java`
- `BudgetTrackerGUI.java`
- `compile_and_run.bat` (Windows)
- `compile_and_run.sh` (macOS/Linux)

### Step 2: Compile the Application

#### Windows Users
1. Open Command Prompt
2. Navigate to the folder containing the Java files
3. Run the batch file:
   ```cmd
   compile_and_run.bat
   ```

#### macOS/Linux Users
1. Open Terminal
2. Navigate to the folder containing the Java files
3. Make the script executable:
   ```bash
   chmod +x compile_and_run.sh
   ```
4. Run the script:
   ```bash
   ./compile_and_run.sh
   ```

#### Manual Compilation
If the scripts don't work, you can compile manually:

```bash
# Compile all Java files
javac *.java

# Run the application
java BudgetTrackerGUI
```

### Step 3: First Run

1. The application window should open
2. You'll see an empty table and input fields
3. Try adding a test entry to verify everything works

## Troubleshooting Installation

### Java Not Found Error

**Problem**: `'java' is not recognized as an internal or external command`

**Solutions**:
1. **Check Java Installation**:
   - Verify Java is installed: `java -version`
   - If not installed, follow the Java installation steps above

2. **Check PATH Environment Variable**:
   - Add Java bin directory to your system PATH
   - Restart command prompt/terminal after changing PATH

3. **Windows PATH Setup**:
   - Open System Properties → Advanced → Environment Variables
   - Add `C:\Program Files\Java\jdk-11\bin` to PATH
   - Restart computer if necessary

### Compilation Errors

**Problem**: `javac: command not found`

**Solutions**:
1. Install JDK (not just JRE)
2. Ensure `javac` is in your PATH
3. Use full path to javac if necessary

**Problem**: Compilation errors in source code

**Solutions**:
1. Check that all Java files are in the same directory
2. Verify file names match exactly (case-sensitive)
3. Check for syntax errors in the source code

### Runtime Errors

**Problem**: `Exception in thread "main" java.lang.NoClassDefFoundError`

**Solutions**:
1. Ensure all .class files are generated
2. Run from the correct directory
3. Check classpath if using custom locations

**Problem**: GUI not displaying properly

**Solutions**:
1. Check Java version compatibility
2. Try different look and feel settings
3. Verify display settings and resolution

## Alternative Installation Methods

### Using an IDE

#### Eclipse
1. Download and install Eclipse IDE
2. Create a new Java project
3. Import the Java source files
4. Right-click project → Run As → Java Application

#### IntelliJ IDEA
1. Download and install IntelliJ IDEA
2. Create a new project
3. Add the Java source files
4. Run the BudgetTrackerGUI class

#### Visual Studio Code
1. Install Java Extension Pack
2. Open the project folder
3. Use Ctrl+Shift+P → "Java: Run Java"

### Using Build Tools

#### Maven
Create a `pom.xml` file:
```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.budgettracker</groupId>
    <artifactId>budget-tracker</artifactId>
    <version>1.0</version>
    <properties>
        <maven.compiler.source>8</maven.compiler.source>
        <maven.compiler.target>8</maven.compiler.target>
    </properties>
</project>
```

Then run:
```bash
mvn compile exec:java -Dexec.mainClass="BudgetTrackerGUI"
```

## Post-Installation

### Creating Desktop Shortcut (Windows)

1. Right-click on desktop → New → Shortcut
2. Enter path: `java -jar path\to\your\BudgetTrackerGUI.jar`
3. Name the shortcut "Budget Tracker"

### Creating Application Launcher (macOS)

1. Open Automator
2. Create new Application
3. Add "Run Shell Script" action
4. Enter: `cd /path/to/your/app && java BudgetTrackerGUI`
5. Save as application

### Creating Desktop Entry (Linux)

Create `~/.local/share/applications/budget-tracker.desktop`:
```ini
[Desktop Entry]
Version=1.0
Type=Application
Name=Budget Tracker
Comment=Household Budget Management Application
Exec=java -cp /path/to/your/app BudgetTrackerGUI
Icon=budget-tracker
Terminal=false
Categories=Office;Finance;
```

## Uninstallation

To remove the application:

1. **Delete Application Files**: Remove the folder containing the Java files
2. **Remove Data Files**: Delete any saved budget data files (optional)
3. **Java**: Keep Java installed as it may be used by other applications

## Support

If you encounter issues during installation:

1. **Check System Requirements**: Ensure your system meets all requirements
2. **Verify Java Installation**: Confirm Java is properly installed and configured
3. **Check File Permissions**: Ensure you have read/write permissions in the application folder
4. **Review Error Messages**: Check command prompt/terminal output for specific error details
5. **Try Alternative Methods**: Use an IDE or different installation approach

## Next Steps

After successful installation:

1. **Read the User Manual**: Review `User_Manual.md` for detailed usage instructions
2. **Try Sample Data**: Add a few test entries to familiarize yourself with the interface
3. **Save Your Data**: Use the "Save to File" feature to create your first budget file
4. **Explore Features**: Try filtering, editing, and other application features

---

**Installation Guide Version**: 1.0  
**Last Updated**: 2024  
**Compatible With**: Budget Tracker Application v1.0
