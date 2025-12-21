package db;

import java.sql.*;
import java.nio.file.*;
import java.io.*;

/**
 * DBConnection for SQLite. Initializes DB from database/database.sql.
 */
public class DBConnection {
    private static final String DB_FILE = "database/olp.db";
    private static final String JDBC_URL = "jdbc:sqlite:" + DB_FILE;

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC"); // 🔑 REQUIRED for Java 17+
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQLite JDBC driver not found", e);
        }
        return DriverManager.getConnection(JDBC_URL);
    }


    public static void initializeDatabase() throws Exception {
        Path p = Paths.get(DB_FILE);
        if (Files.exists(p)) return;
        Files.createDirectories(p.getParent());
        try (Connection c = getConnection()) {
            Path sqlPath = Paths.get("database", "database.sql");
            if (!Files.exists(sqlPath)) throw new FileNotFoundException("database/database.sql not found");
            String sql = new String(Files.readAllBytes(sqlPath));
            // split on semicolon followed by newline or end
            String[] statements = sql.split(";\\s*\\n");
            try (Statement st = c.createStatement()) {
                for (String stmt : statements) {
                    stmt = stmt.trim();
                    if (stmt.isEmpty()) continue;
                    st.execute(stmt);
                }
            }
        } catch (SQLException ex) {
            throw new Exception("Failed to initialize DB: " + ex.getMessage(), ex);
        }
    }
}
