@echo off
echo Compiling Movie Watchlist Application...

cd src

:: Compile all Java files with MySQL JDBC in classpath
javac -cp "../lib/*" *.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo Class files created:
    dir *.class
    echo.
    echo To run the application, use: run.bat
) else (
    echo Compilation failed!
    echo.
    echo Please check:
    echo 1. Java is installed and in PATH
    echo 2. MySQL JDBC driver (mysql-connector-j-8.2.0.jar) is in lib/ directory
    echo 3. All Java files are syntactically correct
)

pause
