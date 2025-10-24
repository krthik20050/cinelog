@echo off
echo === Database Backend Commands ===
echo.

echo 1. COMPILE ALL CLASSES
echo javac -cp "../lib/*" *.java
javac -cp "../lib/*" *.java
echo.

echo 2. RUN DATABASE EXPLORER (Shows all tables and data)
echo java -cp ".;../lib/sqlite-jdbc-3.36.0.3.jar" DatabaseExplorer
echo.

echo 3. RUN INTERACTIVE CLI (Search, add, manage data)
echo java -cp ".;../lib/sqlite-jdbc-3.36.0.3.jar" DatabaseCLI
echo.

echo 4. RUN MAIN GUI APPLICATION
echo java -cp ".;../lib/sqlite-jdbc-3.36.0.3.jar" MovieWatchlistAppSimple
echo.

echo === Available Database Operations ===
echo - Display all tables and their structure
echo - Show all watchlist entries
echo - Search entries by title, genre, or status
echo - Add new entries via command line
echo - Count entries by status and genre
echo - Interactive database management
echo.

pause