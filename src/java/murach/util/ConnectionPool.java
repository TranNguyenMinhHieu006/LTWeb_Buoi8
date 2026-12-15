package murach.util;

import java.sql.*;

public class ConnectionPool {

    private static ConnectionPool pool = null;

    private ConnectionPool() {}

    public static synchronized ConnectionPool getInstance() {
        if (pool == null) {
            pool = new ConnectionPool();
        }
        return pool;
    }

    public Connection getConnection() {
        String user = getDatabaseSetting("DB_USER");
        String password = getDatabaseSetting("DB_PASSWORD");
        if (password == null) {
            password = getDatabaseSetting("DB_PASS");
        }
        if (user == null || password == null) {
            throw new IllegalStateException(
                    "Set DB_USER and DB_PASSWORD (or DB_PASS) as JVM properties or environment variables.");
        }

        String url = getDatabaseSetting("DB_URL");
        if (url == null) {
            url = "jdbc:postgresql://localhost:5432/murach";
        }
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    private String getDatabaseSetting(String name) {
        String value = System.getProperty(name);
        return value != null && !value.isBlank() ? value : System.getenv(name);
    }

    public void freeConnection(Connection c) {
        try {
            if (c != null) {
                c.close();
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}