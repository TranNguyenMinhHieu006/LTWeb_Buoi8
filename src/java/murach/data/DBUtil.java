package murach.data;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.sql.*;
import java.util.Properties;

public class DBUtil {

    private static final EntityManagerFactory ENTITY_MANAGER_FACTORY =
            createEntityManagerFactory();

    private static EntityManagerFactory createEntityManagerFactory() {
        String user = getDatabaseSetting("DB_USER");
        String password = getDatabaseSetting("DB_PASSWORD");
        if (password == null) {
            password = getDatabaseSetting("DB_PASS");
        }
        if (user == null || password == null) {
            throw new IllegalStateException(
                    "Set DB_USER and DB_PASSWORD (or DB_PASS) as JVM properties or environment variables.");
        }

        Properties properties = new Properties();
        properties.setProperty("jakarta.persistence.jdbc.user", user);
        properties.setProperty("jakarta.persistence.jdbc.password", password);

        String url = getDatabaseSetting("DB_URL");
        if (url != null) {
            properties.setProperty("jakarta.persistence.jdbc.url", url);
        }
        return Persistence.createEntityManagerFactory("murachPU", properties);
    }

    private static String getDatabaseSetting(String name) {
        String value = System.getProperty(name);
        return value != null && !value.isBlank() ? value : System.getenv(name);
    }

    public static EntityManagerFactory getEntityManagerFactory() {
        return ENTITY_MANAGER_FACTORY;
    }

    public static void closeStatement(Statement s) {
        try {
            if (s != null) {
                s.close();
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public static void closePreparedStatement(Statement ps) {
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public static void closeResultSet(ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}