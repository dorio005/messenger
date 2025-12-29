package ru.fevo.messenger.repository.postgres;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PostgresRepository {
    protected Connection connection;

    public PostgresRepository() {
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/messenger_db", "postgres", "2816");
        } catch (SQLException e) {
            throw new RuntimeException("Failed to connect to the database", e);
        }
    }

    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to close the database connection", e);
        }
    }
}