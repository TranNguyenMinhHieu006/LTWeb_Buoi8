package murach.data;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.sql.*;
import java.util.Properties;
import murach.util.DatabaseConfig;

public class DBUtil {

    private static final EntityManagerFactory ENTITY_MANAGER_FACTORY =
            createEntityManagerFactory();

    private static EntityManagerFactory createEntityManagerFactory() {
        Properties properties = new Properties();
        properties.setProperty("jakarta.persistence.jdbc.user", DatabaseConfig.getRequiredUser());
        properties.setProperty("jakarta.persistence.jdbc.password", DatabaseConfig.getRequiredPassword());
        properties.setProperty("jakarta.persistence.jdbc.url", DatabaseConfig.getJdbcUrl());
        return Persistence.createEntityManagerFactory("murachPU", properties);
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