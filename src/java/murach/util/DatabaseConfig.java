package murach.util;

import java.net.URI;

public final class DatabaseConfig {

    private DatabaseConfig() {}

    public static String getUser() {
        return getSetting("DB_USER");
    }

    public static String getPassword() {
        String password = getSetting("DB_PASSWORD");
        return password != null ? password : getSetting("DB_PASS");
    }

    public static String getJdbcUrl() {
        String url = getSetting("DB_URL");
        if (url == null) {
            return "jdbc:postgresql://localhost:5432/murach";
        }

        if (url.startsWith("postgres://") || url.startsWith("postgresql://")) {
            URI uri = URI.create(url);
            if (uri.getHost() == null) {
                throw new IllegalArgumentException("DB_URL must include a PostgreSQL host.");
            }

            String host = uri.getHost();
            StringBuilder jdbcUrl = new StringBuilder("jdbc:postgresql://");
            if (host.contains(":")) {
                jdbcUrl.append('[').append(host).append(']');
            } else {
                jdbcUrl.append(host);
            }
            if (uri.getPort() >= 0) {
                jdbcUrl.append(':').append(uri.getPort());
            }
            if (uri.getRawPath() != null) {
                jdbcUrl.append(uri.getRawPath());
            }
            if (uri.getRawQuery() != null) {
                jdbcUrl.append('?').append(uri.getRawQuery());
            }
            return jdbcUrl.toString();
        }

        return url;
    }

    public static String getRequiredUser() {
        String user = getUser();
        if (user == null) {
            throw new IllegalStateException("Set DB_USER as a JVM property or environment variable.");
        }
        return user;
    }

    public static String getRequiredPassword() {
        String password = getPassword();
        if (password == null) {
            throw new IllegalStateException(
                    "Set DB_PASSWORD or DB_PASS as a JVM property or environment variable.");
        }
        return password;
    }

    private static String getSetting(String name) {
        String value = System.getProperty(name);
        if (value == null || value.isBlank()) {
            value = System.getenv(name);
        }
        return value == null || value.isBlank() ? null : value;
    }
}
