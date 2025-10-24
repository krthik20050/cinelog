@echo off
echo Compiling Movie Watchlist Application...

cd src

:: Compile all Java files
javac -cp "../lib/*" *.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo Running Movie Watchlist Application...
    java -cp ".;..\lib\sqlite-jdbc-3.36.0.3.jar" MovieWatchlistAppSimple
) else (
    echo Compilation failed!
    echo.
    echo Please ensure:
    echo 1. Java is installed and in PATH
    echo 2. MySQL JDBC driver is in lib/ directory
    echo 3. All Java files are syntactically correct
)

pause
