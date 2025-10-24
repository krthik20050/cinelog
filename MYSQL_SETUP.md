# MySQL/MariaDB Setup Instructions for Movie Watchlist

## Prerequisites

1. **Install MySQL or MariaDB Server**
   - MySQL: https://dev.mysql.com/downloads/mysql/
   - MariaDB: https://mariadb.org/download/

## Database Setup

1. **Start your MySQL/MariaDB server**

2. **Create the database:**
   ```sql
   CREATE DATABASE watchlistdb;
   ```

3. **Create a user (optional, or use root):**
   ```sql
   CREATE USER 'watchlist_user'@'localhost' IDENTIFIED BY 'your_password';
   GRANT ALL PRIVILEGES ON watchlistdb.* TO 'watchlist_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

## Application Configuration

1. **Update database credentials in `src/DatabaseManager.java`:**
   ```java
   private static final String DB_URL = "jdbc:mysql://localhost:3306/watchlistdb?useSSL=false&serverTimezone=UTC";
   private static final String DB_USER = "root"; // or your username
   private static final String DB_PASS = "password"; // your password
   ```

2. **Default settings:**
   - Database: `watchlistdb`
   - Username: `root`
   - Password: `password`
   - Port: `3306`

## Running the Application

1. **Compile:** `compile.bat`
2. **Run:** `run.bat`

The application will automatically create the `watchlist` table when it first connects.

## Troubleshooting

- **Connection refused:** Make sure MySQL/MariaDB server is running
- **Access denied:** Check username/password in DatabaseManager.java
- **Database not found:** Create the `watchlistdb` database first
- **Driver not found:** Ensure `mysql-connector-j-8.2.0.jar` is in the `lib/` folder