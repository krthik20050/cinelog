# Movie Watchlist Application

A Java Swing-based desktop application for managing your movie/series watchlist with SQLite database support.

## Project Structure

```
MovieWatchlist/
├── src/
│   ├── MovieWatchlistApp.java  (Main application with GUI)
│   ├── DatabaseManager.java    (Database operations)
│   └── Movie.java             (Movie data model)
├── lib/
│   ├── sqlite-jdbc-3.46.0.0.jar (SQLite JDBC driver)
│   └── README.md              (Download instructions)
├── compile.bat                (Compilation script)
├── run.bat                   (Run application script)
└── watchlist.db              (SQLite database - auto-created)
```

## Features

- ✅ Add, update, and delete movie/series entries
- ✅ SQLite database for persistent storage
- ✅ Filter by genre or status
- ✅ Search functionality
- ✅ Modern GUI with Swing
- ✅ Date tracking for when entries were added
- ✅ Data validation

## Prerequisites

1. **Java Development Kit (JDK) 8 or higher**
2. **SQLite JDBC Driver** - Place `sqlite-jdbc-3.46.0.0.jar` in the `lib/` directory

## Setup Instructions

### 1. Download SQLite JDBC Driver

Download the SQLite JDBC driver and place it in the `lib/` directory:

**Direct Download:**
https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.46.0.0/sqlite-jdbc-3.46.0.0.jar

**Using PowerShell:**
```powershell
cd lib
Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.46.0.0/sqlite-jdbc-3.46.0.0.jar' -OutFile 'sqlite-jdbc-3.46.0.0.jar'
```

### 2. Compile the Application

Double-click `compile.bat` or run from command prompt:
```cmd
compile.bat
```

### 3. Run the Application

Double-click `run.bat` or run from command prompt:
```cmd
run.bat
```

## Manual Compilation & Execution

If the batch files don't work, use these commands:

```cmd
cd src
javac -cp "../lib/*" *.java
java -cp ".;../lib/*" MovieWatchlistApp
```

## Application Usage

### Adding Entries
1. Enter movie/series title
2. Select genre from dropdown
3. Select status (Pending/Watched)
4. Click "Add Entry"

### Updating Entries
1. Click on a row in the table to select it
2. Modify the details in the input fields
3. Click "Update Selected"

### Deleting Entries
1. Click on a row in the table to select it
2. Click "Delete Selected"
3. Confirm deletion

### Filtering & Searching
- Use the **Filter** dropdown to show only specific genres or statuses
- Use the **Search** field to find movies by title
- Click **Refresh** to reset filters and show all entries

## Database Schema

The application creates a SQLite database (`watchlist.db`) with the following table:

```sql
CREATE TABLE movies (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT NOT NULL,
    genre TEXT NOT NULL,
    status TEXT NOT NULL,
    date_added DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

## Supported Genres

- Action
- Comedy
- Drama
- Horror
- Sci-Fi
- Romance
- Thriller
- Documentary
- Animation
- Other

## Supported Statuses

- Pending (not yet watched)
- Watched (already seen)

## Troubleshooting

### "Could not find or load main class" Error
- Ensure you're running from the correct directory
- Check that all `.class` files were compiled successfully
- Verify the SQLite JDBC driver is in the `lib/` directory

### "SQLException" or Database Errors
- Ensure the SQLite JDBC driver is properly placed in `lib/`
- Check file permissions in the application directory
- Try deleting `watchlist.db` to recreate the database

### Compilation Errors
- Verify Java JDK is installed and in PATH
- Check that all source files are in the `src/` directory
- Ensure the SQLite JDBC driver is downloaded

## Features Demonstrated

This project showcases:
- **Object-Oriented Programming** (Classes, Inheritance, Encapsulation)
- **Database Integration** (JDBC, SQL operations)
- **GUI Development** (Java Swing components)
- **Event Handling** (Button clicks, table selection)
- **File I/O Operations** (Database file management)
- **Error Handling** (Try-catch blocks, validation)

## Future Enhancements

Potential improvements:
- Export/Import functionality
- Rating system
- Multiple categories (Movies, TV Shows, Documentaries)
- Advanced search filters
- Backup and restore features
- Dark theme support
