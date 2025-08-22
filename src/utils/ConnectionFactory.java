package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import config.DatabaseConfig;

public class ConnectionFactory {
    private static DatabaseConfig config = new DatabaseConfig();

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver PostgreSQL não encontrado", e);
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    config.getUrl(),
                    config.getUser(),
                    config.getPassword());
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar com o banco de dados", e);
        }
    }
}