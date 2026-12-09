package com.mycompany.pokjaiv.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public final class DatabaseConnection {

    private static final String DATABASE = "db_pokja4";
    private static final String HOST = setting("POKJA_DB_HOST", "localhost");
    private static final String PORT = setting("POKJA_DB_PORT", "3306");
    private static final String USER = setting("POKJA_DB_USER", "root");
    private static final String PASSWORD = setting("POKJA_DB_PASSWORD", "");
    private static final String OPTIONS =
            "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    private DatabaseConnection() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE + OPTIONS,
                USER, PASSWORD);
    }

    static Connection getServerConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://" + HOST + ":" + PORT + "/" + OPTIONS,
                USER, PASSWORD);
    }

    static String getDatabaseName() {
        return DATABASE;
    }

    private static String setting(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty() ? fallback : value.trim();
    }
}
