package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnection {

    private static final String DEFAULT_URL = "jdbc:postgresql://localhost:5432/tournamentOrganizer";
    private static final String DEFAULT_USER = "postgres";
    private static final String DEFAULT_PASSWORD = "root";

    private DatabaseConnection() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url(), user(), password());
    }

    public static String url() {
        return envOrDefault("DB_URL", DEFAULT_URL);
    }

    public static String user() {
        return envOrDefault("DB_USER", DEFAULT_USER);
    }

    private static String password() {
        return envOrDefault("DB_PASSWORD", DEFAULT_PASSWORD);
    }

    private static String envOrDefault(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null ? defaultValue : value;
    }
}
